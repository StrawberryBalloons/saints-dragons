package com.strawberry.saintsdragons.common.network;

import com.strawberry.saintsdragons.platform.Services;
import com.strawberry.saintsdragons.server.entity.npc.dialogue.DialogueDefinition;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public record MessageDialogueOpen(int entityId, ResourceLocation dialogueId, String nodeId, String nodeType,
                                  Component speaker, Component text,
                                  List<Choice> choices) {

    public MessageDialogueOpen {
        choices = List.copyOf(choices);
    }

    public static MessageDialogueOpen fromNode(int entityId, ResourceLocation dialogueId, String nodeId, DialogueDefinition.Node node) {
        List<Choice> choices = new ArrayList<>();

        for (DialogueDefinition.Choice choice : node.choices()) {
            choices.add(new Choice(choice.text(), choice.next()));
        }

        return new MessageDialogueOpen(
                entityId,
                dialogueId,
                nodeId,
                node.type().name(),
                node.speaker(),
                node.text(),
                choices
        );
    }

    public static void encode(MessageDialogueOpen message, FriendlyByteBuf buffer) {
        buffer.writeInt(message.entityId);
        buffer.writeResourceLocation(message.dialogueId);
        buffer.writeUtf(message.nodeId, 128);
        buffer.writeUtf(message.nodeType, 32);

        RegistryFriendlyByteBuf registryBuffer = (RegistryFriendlyByteBuf) buffer;

        ComponentSerialization.TRUSTED_STREAM_CODEC.encode(registryBuffer, message.speaker);
        ComponentSerialization.TRUSTED_STREAM_CODEC.encode(registryBuffer, message.text);

        buffer.writeInt(message.choices.size());

        for (Choice choice : message.choices) {
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(registryBuffer, choice.text());
            buffer.writeUtf(choice.next(), 128);
        }
    }

    public static MessageDialogueOpen decode(FriendlyByteBuf buffer) {
        int entityId = buffer.readInt();
        ResourceLocation dialogueId = buffer.readResourceLocation();
        String nodeId = buffer.readUtf(128);
        String nodeType = buffer.readUtf(32);

        RegistryFriendlyByteBuf registryBuffer = (RegistryFriendlyByteBuf) buffer;

        Component speaker = ComponentSerialization.TRUSTED_STREAM_CODEC.decode(registryBuffer);
        Component text = ComponentSerialization.TRUSTED_STREAM_CODEC.decode(registryBuffer);

        int size = buffer.readInt();
        List<Choice> choices = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            Component choiceText = ComponentSerialization.TRUSTED_STREAM_CODEC.decode(registryBuffer);
            choices.add(new Choice(choiceText, buffer.readUtf(128)));
        }

        return new MessageDialogueOpen(
                entityId,
                dialogueId,
                nodeId,
                nodeType,
                speaker,
                text,
                choices
        );
    }

    public static void handle(MessageDialogueOpen message) {
        Services.PLATFORM.runOnClient(() ->
                com.strawberry.saintsdragons.client.network.ClientPacketHandlers.handleDialogueOpen(message)
        );
    }

    public record Choice(Component text, String next) {
    }
}