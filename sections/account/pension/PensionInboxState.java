package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationMessageEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionInboxState.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "", "<init>", "()V", "Loading", "Error", "Empty", "FinishActivity", "Conversations", "Messages", "Lcom/moneyfarm/sections/account/pension/PensionInboxState$Conversations;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState$Empty;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState$Error;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState$FinishActivity;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState$Loading;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState$Messages;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PensionInboxState {
    public static final int $stable = 0;

    public /* synthetic */ PensionInboxState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PensionInboxState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState$Loading;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading extends PensionInboxState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 877445899;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
            super(null);
        }
    }

    private PensionInboxState() {
    }

    /* compiled from: PensionInboxState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState$Error;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "conversation", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;)V", "getConversation", "()Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error extends PensionInboxState {
        public static final int $stable = 8;
        private final PensionConversationEntity conversation;

        public static /* synthetic */ Error copy$default(Error error, PensionConversationEntity pensionConversationEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                pensionConversationEntity = error.conversation;
            }
            return error.copy(pensionConversationEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }

        public final Error copy(PensionConversationEntity conversation) {
            return new Error(conversation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.conversation, ((Error) other).conversation);
        }

        public int hashCode() {
            PensionConversationEntity pensionConversationEntity = this.conversation;
            if (pensionConversationEntity == null) {
                return 0;
            }
            return pensionConversationEntity.hashCode();
        }

        public String toString() {
            return "Error(conversation=" + this.conversation + ")";
        }

        public Error(PensionConversationEntity pensionConversationEntity) {
            super(null);
            this.conversation = pensionConversationEntity;
        }

        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }
    }

    /* compiled from: PensionInboxState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState$Empty;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Empty extends PensionInboxState {
        public static final int $stable = 0;
        public static final Empty INSTANCE = new Empty();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Empty)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1272614620;
        }

        public String toString() {
            return "Empty";
        }

        private Empty() {
            super(null);
        }
    }

    /* compiled from: PensionInboxState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState$FinishActivity;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FinishActivity extends PensionInboxState {
        public static final int $stable = 0;
        public static final FinishActivity INSTANCE = new FinishActivity();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishActivity)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -350754797;
        }

        public String toString() {
            return "FinishActivity";
        }

        private FinishActivity() {
            super(null);
        }
    }

    /* compiled from: PensionInboxState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState$Conversations;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "conversations", "", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "isRefreshing", "", "<init>", "(Ljava/util/List;Z)V", "getConversations", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Conversations extends PensionInboxState {
        public static final int $stable = 8;
        private final List<PensionConversationEntity> conversations;
        private final boolean isRefreshing;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Conversations copy$default(Conversations conversations, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = conversations.conversations;
            }
            if ((i & 2) != 0) {
                z = conversations.isRefreshing;
            }
            return conversations.copy(list, z);
        }

        public final List<PensionConversationEntity> component1() {
            return this.conversations;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsRefreshing() {
            return this.isRefreshing;
        }

        public final Conversations copy(List<PensionConversationEntity> conversations, boolean isRefreshing) {
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            return new Conversations(conversations, isRefreshing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Conversations)) {
                return false;
            }
            Conversations conversations = (Conversations) other;
            return Intrinsics.areEqual(this.conversations, conversations.conversations) && this.isRefreshing == conversations.isRefreshing;
        }

        public int hashCode() {
            return (this.conversations.hashCode() * 31) + Boolean.hashCode(this.isRefreshing);
        }

        public String toString() {
            return "Conversations(conversations=" + this.conversations + ", isRefreshing=" + this.isRefreshing + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Conversations(List<PensionConversationEntity> conversations, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            this.conversations = conversations;
            this.isRefreshing = z;
        }

        public final List<PensionConversationEntity> getConversations() {
            return this.conversations;
        }

        public final boolean isRefreshing() {
            return this.isRefreshing;
        }
    }

    /* compiled from: PensionInboxState.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JU\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxState$Messages;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "conversation", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "messages", "", "Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;", "isRefreshing", "", "showAlert", "newMessageAdded", "message", "", "userInitials", "<init>", "(Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;Ljava/util/List;ZZZLjava/lang/String;Ljava/lang/String;)V", "getConversation", "()Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "getMessages", "()Ljava/util/List;", "()Z", "getShowAlert", "getNewMessageAdded", "getMessage", "()Ljava/lang/String;", "getUserInitials", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Messages extends PensionInboxState {
        public static final int $stable = 8;
        private final PensionConversationEntity conversation;
        private final boolean isRefreshing;
        private final String message;
        private final List<PensionConversationMessageEntity> messages;
        private final boolean newMessageAdded;
        private final boolean showAlert;
        private final String userInitials;

        public static /* synthetic */ Messages copy$default(Messages messages, PensionConversationEntity pensionConversationEntity, List list, boolean z, boolean z2, boolean z3, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                pensionConversationEntity = messages.conversation;
            }
            if ((i & 2) != 0) {
                list = messages.messages;
            }
            if ((i & 4) != 0) {
                z = messages.isRefreshing;
            }
            if ((i & 8) != 0) {
                z2 = messages.showAlert;
            }
            if ((i & 16) != 0) {
                z3 = messages.newMessageAdded;
            }
            if ((i & 32) != 0) {
                str = messages.message;
            }
            if ((i & 64) != 0) {
                str2 = messages.userInitials;
            }
            String str3 = str;
            String str4 = str2;
            boolean z4 = z3;
            boolean z5 = z;
            return messages.copy(pensionConversationEntity, list, z5, z2, z4, str3, str4);
        }

        /* renamed from: component1, reason: from getter */
        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }

        public final List<PensionConversationMessageEntity> component2() {
            return this.messages;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsRefreshing() {
            return this.isRefreshing;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getShowAlert() {
            return this.showAlert;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getNewMessageAdded() {
            return this.newMessageAdded;
        }

        /* renamed from: component6, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component7, reason: from getter */
        public final String getUserInitials() {
            return this.userInitials;
        }

        public final Messages copy(PensionConversationEntity conversation, List<PensionConversationMessageEntity> messages, boolean isRefreshing, boolean showAlert, boolean newMessageAdded, String message, String userInitials) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(userInitials, "userInitials");
            return new Messages(conversation, messages, isRefreshing, showAlert, newMessageAdded, message, userInitials);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Messages)) {
                return false;
            }
            Messages messages = (Messages) other;
            return Intrinsics.areEqual(this.conversation, messages.conversation) && Intrinsics.areEqual(this.messages, messages.messages) && this.isRefreshing == messages.isRefreshing && this.showAlert == messages.showAlert && this.newMessageAdded == messages.newMessageAdded && Intrinsics.areEqual(this.message, messages.message) && Intrinsics.areEqual(this.userInitials, messages.userInitials);
        }

        public int hashCode() {
            return (((((((((((this.conversation.hashCode() * 31) + this.messages.hashCode()) * 31) + Boolean.hashCode(this.isRefreshing)) * 31) + Boolean.hashCode(this.showAlert)) * 31) + Boolean.hashCode(this.newMessageAdded)) * 31) + this.message.hashCode()) * 31) + this.userInitials.hashCode();
        }

        public String toString() {
            return "Messages(conversation=" + this.conversation + ", messages=" + this.messages + ", isRefreshing=" + this.isRefreshing + ", showAlert=" + this.showAlert + ", newMessageAdded=" + this.newMessageAdded + ", message=" + this.message + ", userInitials=" + this.userInitials + ")";
        }

        public final PensionConversationEntity getConversation() {
            return this.conversation;
        }

        public final List<PensionConversationMessageEntity> getMessages() {
            return this.messages;
        }

        public final boolean isRefreshing() {
            return this.isRefreshing;
        }

        public final boolean getShowAlert() {
            return this.showAlert;
        }

        public final boolean getNewMessageAdded() {
            return this.newMessageAdded;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getUserInitials() {
            return this.userInitials;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Messages(PensionConversationEntity conversation, List<PensionConversationMessageEntity> messages, boolean z, boolean z2, boolean z3, String message, String userInitials) {
            super(null);
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(userInitials, "userInitials");
            this.conversation = conversation;
            this.messages = messages;
            this.isRefreshing = z;
            this.showAlert = z2;
            this.newMessageAdded = z3;
            this.message = message;
            this.userInitials = userInitials;
        }
    }
}
