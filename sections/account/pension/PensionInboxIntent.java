package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionInboxIntent.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxIntent;", "", "<init>", "()V", "NavigateBack", "RefreshConversations", "LoadMessages", "SendNewMessage", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$LoadMessages;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$NavigateBack;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$RefreshConversations;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$SendNewMessage;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PensionInboxIntent {
    public static final int $stable = 0;

    public /* synthetic */ PensionInboxIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PensionInboxIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$NavigateBack;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateBack extends PensionInboxIntent {
        public static final int $stable = 0;
        public static final NavigateBack INSTANCE = new NavigateBack();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateBack)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1873244534;
        }

        public String toString() {
            return "NavigateBack";
        }

        private NavigateBack() {
            super(null);
        }
    }

    private PensionInboxIntent() {
    }

    /* compiled from: PensionInboxIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$RefreshConversations;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RefreshConversations extends PensionInboxIntent {
        public static final int $stable = 0;
        public static final RefreshConversations INSTANCE = new RefreshConversations();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshConversations)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1429684915;
        }

        public String toString() {
            return "RefreshConversations";
        }

        private RefreshConversations() {
            super(null);
        }
    }

    /* compiled from: PensionInboxIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$LoadMessages;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent;", "conversation", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;)V", "getConversation", "()Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LoadMessages extends PensionInboxIntent {
        public static final int $stable = 8;
        private final PensionConversationEntity conversation;

        public static /* synthetic */ LoadMessages copy$default(LoadMessages loadMessages, PensionConversationEntity pensionConversationEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                pensionConversationEntity = loadMessages.conversation;
            }
            return loadMessages.copy(pensionConversationEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }

        public final LoadMessages copy(PensionConversationEntity conversation) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            return new LoadMessages(conversation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadMessages) && Intrinsics.areEqual(this.conversation, ((LoadMessages) other).conversation);
        }

        public int hashCode() {
            return this.conversation.hashCode();
        }

        public String toString() {
            return "LoadMessages(conversation=" + this.conversation + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadMessages(PensionConversationEntity conversation) {
            super(null);
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            this.conversation = conversation;
        }

        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }
    }

    /* compiled from: PensionInboxIntent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxIntent$SendNewMessage;", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent;", "conversation", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "message", "", "<init>", "(Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;Ljava/lang/String;)V", "getConversation", "()Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SendNewMessage extends PensionInboxIntent {
        public static final int $stable = 8;
        private final PensionConversationEntity conversation;
        private final String message;

        public static /* synthetic */ SendNewMessage copy$default(SendNewMessage sendNewMessage, PensionConversationEntity pensionConversationEntity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                pensionConversationEntity = sendNewMessage.conversation;
            }
            if ((i & 2) != 0) {
                str = sendNewMessage.message;
            }
            return sendNewMessage.copy(pensionConversationEntity, str);
        }

        /* renamed from: component1, reason: from getter */
        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final SendNewMessage copy(PensionConversationEntity conversation, String message) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(message, "message");
            return new SendNewMessage(conversation, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SendNewMessage)) {
                return false;
            }
            SendNewMessage sendNewMessage = (SendNewMessage) other;
            return Intrinsics.areEqual(this.conversation, sendNewMessage.conversation) && Intrinsics.areEqual(this.message, sendNewMessage.message);
        }

        public int hashCode() {
            return (this.conversation.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "SendNewMessage(conversation=" + this.conversation + ", message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendNewMessage(PensionConversationEntity conversation, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(message, "message");
            this.conversation = conversation;
            this.message = message;
        }

        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}
