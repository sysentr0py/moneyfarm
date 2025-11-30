package com.moneyfarm.sections.inbox;

import android.icu.util.Calendar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.MessageData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.inbox.InboxViewModel;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.messages.inbox.InboxMessageManager;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InboxViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel;", "Lcom/moneyfarm/MfViewModel;", "<init>", "()V", "_inboxFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;", "inboxFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getInboxFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "handleUrlChannel", "Lkotlinx/coroutines/channels/Channel;", "", "handleUrlFlow", "Lkotlinx/coroutines/flow/Flow;", "getHandleUrlFlow", "()Lkotlinx/coroutines/flow/Flow;", "toolbarTitle", "getToolbarTitle", "()Ljava/lang/String;", "fetchMessages", "", "refreshInbox", "inboxMessageManager", "Lcom/salesforce/marketingcloud/messages/inbox/InboxMessageManager;", "readMessage", "message", "Lcom/salesforce/marketingcloud/messages/inbox/InboxMessage;", "UiState", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InboxViewModel extends MfViewModel {
    private final MutableStateFlow<UiState> _inboxFlow;
    private final Channel<String> handleUrlChannel;
    private final Flow<String> handleUrlFlow;
    private final StateFlow<UiState> inboxFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public InboxViewModel() {
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this._inboxFlow = MutableStateFlow;
        this.inboxFlow = FlowKt.asStateFlow(MutableStateFlow);
        Channel<String> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.handleUrlChannel = Channel$default;
        this.handleUrlFlow = FlowKt.receiveAsFlow(Channel$default);
    }

    /* compiled from: InboxViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;", "", "Loading", "Success", "Empty", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Empty;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Loading;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UiState {

        /* compiled from: InboxViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Loading;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements UiState {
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
                return -1733413890;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: InboxViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;", "data", "", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Success implements UiState {
            public static final int $stable = 8;
            private final List<Entry> data;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = success.data;
                }
                return success.copy(list);
            }

            public final List<Entry> component1() {
                return this.data;
            }

            public final Success copy(List<? extends Entry> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Success(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.data + ")";
            }

            /* compiled from: InboxViewModel.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry;", "", "Heading", "Message", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry$Heading;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry$Message;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public interface Entry {

                /* compiled from: InboxViewModel.kt */
                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry$Heading;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final /* data */ class Heading implements Entry {
                    public static final int $stable = 0;
                    private final String text;

                    public static /* synthetic */ Heading copy$default(Heading heading, String str, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = heading.text;
                        }
                        return heading.copy(str);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final String getText() {
                        return this.text;
                    }

                    public final Heading copy(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        return new Heading(text);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Heading) && Intrinsics.areEqual(this.text, ((Heading) other).text);
                    }

                    public int hashCode() {
                        return this.text.hashCode();
                    }

                    public String toString() {
                        return "Heading(text=" + this.text + ")";
                    }

                    public Heading(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        this.text = text;
                    }

                    public final String getText() {
                        return this.text;
                    }
                }

                /* compiled from: InboxViewModel.kt */
                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry$Message;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success$Entry;", "data", "Lcom/moneyfarm/ds/composables/MessageData;", "<init>", "(Lcom/moneyfarm/ds/composables/MessageData;)V", "getData", "()Lcom/moneyfarm/ds/composables/MessageData;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final /* data */ class Message implements Entry {
                    public static final int $stable = MessageData.$stable;
                    private final MessageData data;

                    public static /* synthetic */ Message copy$default(Message message, MessageData messageData, int i, Object obj) {
                        if ((i & 1) != 0) {
                            messageData = message.data;
                        }
                        return message.copy(messageData);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final MessageData getData() {
                        return this.data;
                    }

                    public final Message copy(MessageData data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        return new Message(data);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Message) && Intrinsics.areEqual(this.data, ((Message) other).data);
                    }

                    public int hashCode() {
                        return this.data.hashCode();
                    }

                    public String toString() {
                        return "Message(data=" + this.data + ")";
                    }

                    public Message(MessageData data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.data = data;
                    }

                    public final MessageData getData() {
                        return this.data;
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Success(List<? extends Entry> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final List<Entry> getData() {
                return this.data;
            }
        }

        /* compiled from: InboxViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Empty;", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;", "data", "Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;)V", "getData", "()Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Empty implements UiState {
            public static final int $stable = EmptyStateData.Generic.$stable;
            private final EmptyStateData.Generic data;

            /* JADX WARN: Multi-variable type inference failed */
            public Empty() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ Empty copy$default(Empty empty, EmptyStateData.Generic generic, int i, Object obj) {
                if ((i & 1) != 0) {
                    generic = empty.data;
                }
                return empty.copy(generic);
            }

            /* renamed from: component1, reason: from getter */
            public final EmptyStateData.Generic getData() {
                return this.data;
            }

            public final Empty copy(EmptyStateData.Generic data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Empty(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Empty) && Intrinsics.areEqual(this.data, ((Empty) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Empty(data=" + this.data + ")";
            }

            public Empty(EmptyStateData.Generic data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public /* synthetic */ Empty(EmptyStateData.Generic generic, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? new EmptyStateData.Generic(null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13954getInboxEmptyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13953getInboxEmptySubtitleJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("notification-01"), null, 17, null) : generic);
            }

            public final EmptyStateData.Generic getData() {
                return this.data;
            }
        }
    }

    public final StateFlow<UiState> getInboxFlow() {
        return this.inboxFlow;
    }

    public final Flow<String> getHandleUrlFlow() {
        return this.handleUrlFlow;
    }

    public final String getToolbarTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13955getInboxTitleJxLJQgU(), new MfSParam[0]);
    }

    public final void fetchMessages() {
        this._inboxFlow.tryEmit(UiState.Loading.INSTANCE);
        MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.sections.inbox.InboxViewModel$$ExternalSyntheticLambda2
            @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
            public final void ready(MarketingCloudSdk marketingCloudSdk) {
                InboxViewModel.fetchMessages$lambda$0(InboxViewModel.this, marketingCloudSdk);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchMessages$lambda$0(InboxViewModel inboxViewModel, MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        InboxMessageManager inboxMessageManager = sdk.getInboxMessageManager();
        Intrinsics.checkNotNullExpressionValue(inboxMessageManager, "<get-inboxMessageManager>(...)");
        inboxViewModel.refreshInbox(inboxMessageManager);
    }

    private final void refreshInbox(final InboxMessageManager inboxMessageManager) {
        inboxMessageManager.refreshInbox(new InboxMessageManager.InboxRefreshListener() { // from class: com.moneyfarm.sections.inbox.InboxViewModel$$ExternalSyntheticLambda1
            @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager.InboxRefreshListener
            public final void onRefreshComplete(boolean z) {
                InboxViewModel.refreshInbox$lambda$3(InboxMessageManager.this, this, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void refreshInbox$lambda$3(final InboxMessageManager inboxMessageManager, final InboxViewModel inboxViewModel, boolean z) {
        UiState.Success success;
        List<InboxMessage> messages = inboxMessageManager.getMessages();
        Intrinsics.checkNotNullExpressionValue(messages, "getMessages(...)");
        MutableStateFlow<UiState> mutableStateFlow = inboxViewModel._inboxFlow;
        if (messages.isEmpty()) {
            success = new UiState.Empty(null, 1, 0 == true ? 1 : 0);
        } else {
            success = INSTANCE.toSuccess(messages, new Function1() { // from class: com.moneyfarm.sections.inbox.InboxViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit refreshInbox$lambda$3$lambda$2;
                    refreshInbox$lambda$3$lambda$2 = InboxViewModel.refreshInbox$lambda$3$lambda$2(InboxViewModel.this, inboxMessageManager, (InboxMessage) obj);
                    return refreshInbox$lambda$3$lambda$2;
                }
            });
        }
        mutableStateFlow.tryEmit(success);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshInbox$lambda$3$lambda$2(InboxViewModel inboxViewModel, InboxMessageManager inboxMessageManager, InboxMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        inboxViewModel.readMessage(inboxMessageManager, message);
        String str = message.url;
        if (str != null) {
            inboxViewModel.handleUrlChannel.mo9388trySendJP2dKIU(str);
        }
        return Unit.INSTANCE;
    }

    private final void readMessage(InboxMessageManager inboxMessageManager, InboxMessage message) {
        inboxMessageManager.setMessageRead(message);
        refreshInbox(inboxMessageManager);
    }

    /* compiled from: InboxViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/inbox/InboxViewModel$Companion;", "", "<init>", "()V", "toSuccess", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState$Success;", "", "Lcom/salesforce/marketingcloud/messages/inbox/InboxMessage;", "onClick", "Lkotlin/Function1;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState.Success toSuccess$default(Companion companion, List list, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            return companion.toSuccess(list, function1);
        }

        public final UiState.Success toSuccess(List<InboxMessage> list, final Function1<? super InboxMessage, Unit> function1) {
            String replace$default;
            String obj;
            String str;
            Intrinsics.checkNotNullParameter(list, "<this>");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                InboxMessage inboxMessage = (InboxMessage) obj2;
                if (inboxMessage.sendDateUtc != null && (str = inboxMessage.subject) != null && !StringsKt.isBlank(str)) {
                    arrayList.add(obj2);
                }
            }
            List<InboxMessage> sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.moneyfarm.sections.inbox.InboxViewModel$Companion$toSuccess$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((InboxMessage) t2).sendDateUtc, ((InboxMessage) t).sendDateUtc);
                }
            });
            List createListBuilder = CollectionsKt.createListBuilder();
            for (final InboxMessage inboxMessage2 : sortedWith) {
                String formatDateLong = MfStringUtils.INSTANCE.formatDateLong(inboxMessage2.sendDateUtc);
                if (formatDateLong != null && (replace$default = StringsKt.replace$default(formatDateLong, String.valueOf(Calendar.getInstance().get(1)), "", false, 4, (Object) null)) != null && (obj = StringsKt.trim((CharSequence) replace$default).toString()) != null) {
                    List<UiState.Success.Entry> list2 = createListBuilder;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (UiState.Success.Entry entry : list2) {
                            if ((entry instanceof UiState.Success.Entry.Heading) && Intrinsics.areEqual(((UiState.Success.Entry.Heading) entry).getText(), obj)) {
                                break;
                            }
                        }
                    }
                    createListBuilder.add(new UiState.Success.Entry.Heading(obj));
                }
                MessageData.Style style = inboxMessage2.getRead() ? MessageData.Style.Read : MessageData.Style.Default;
                String str2 = inboxMessage2.subject;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                String str4 = inboxMessage2.alert;
                String str5 = str4;
                if (str5 == null || StringsKt.isBlank(str5)) {
                    str4 = null;
                }
                createListBuilder.add(new UiState.Success.Entry.Message(new MessageData(style, str3, str4, HugeIcons.INSTANCE.getIcon("bubble-chat"), new Function0() { // from class: com.moneyfarm.sections.inbox.InboxViewModel$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit success$lambda$8$lambda$7$lambda$6$lambda$5;
                        success$lambda$8$lambda$7$lambda$6$lambda$5 = InboxViewModel.Companion.toSuccess$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this, inboxMessage2);
                        return success$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                })));
            }
            return new UiState.Success(CollectionsKt.build(createListBuilder));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit toSuccess$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1, InboxMessage inboxMessage) {
            if (function1 != null) {
                function1.invoke(inboxMessage);
            }
            return Unit.INSTANCE;
        }
    }
}
