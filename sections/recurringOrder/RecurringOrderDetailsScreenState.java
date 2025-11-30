package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import io.sentry.protocol.Request;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderDetailsScreenState.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002+,BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u0019\u0010!\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f0\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003Ja\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R!\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState;", "", "orderId", "", "alert", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$ProblemAlert;", "header", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;", "items", "", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderBreakdownItemUIModelCustomAction;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderBreakdownItemUIModel;", "footerMarkdown", "onEdit", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$ProblemAlert;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getOrderId", "()Ljava/lang/String;", "getAlert", "()Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$ProblemAlert;", "getHeader", "()Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;", "getItems", "()Ljava/util/List;", "getFooterMarkdown", "getOnEdit", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Header", "ProblemAlert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class RecurringOrderDetailsScreenState {
    public static final int $stable = 0;
    private final ProblemAlert alert;
    private final String footerMarkdown;
    private final Header header;
    private final List<TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction>> items;
    private final Function0<Unit> onEdit;
    private final String orderId;

    public static /* synthetic */ RecurringOrderDetailsScreenState copy$default(RecurringOrderDetailsScreenState recurringOrderDetailsScreenState, String str, ProblemAlert problemAlert, Header header, List list, String str2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recurringOrderDetailsScreenState.orderId;
        }
        if ((i & 2) != 0) {
            problemAlert = recurringOrderDetailsScreenState.alert;
        }
        if ((i & 4) != 0) {
            header = recurringOrderDetailsScreenState.header;
        }
        if ((i & 8) != 0) {
            list = recurringOrderDetailsScreenState.items;
        }
        if ((i & 16) != 0) {
            str2 = recurringOrderDetailsScreenState.footerMarkdown;
        }
        if ((i & 32) != 0) {
            function0 = recurringOrderDetailsScreenState.onEdit;
        }
        String str3 = str2;
        Function0 function02 = function0;
        return recurringOrderDetailsScreenState.copy(str, problemAlert, header, list, str3, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component2, reason: from getter */
    public final ProblemAlert getAlert() {
        return this.alert;
    }

    /* renamed from: component3, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    public final List<TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction>> component4() {
        return this.items;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFooterMarkdown() {
        return this.footerMarkdown;
    }

    public final Function0<Unit> component6() {
        return this.onEdit;
    }

    public final RecurringOrderDetailsScreenState copy(String orderId, ProblemAlert alert, Header header, List<TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction>> items, String footerMarkdown, Function0<Unit> onEdit) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(items, "items");
        return new RecurringOrderDetailsScreenState(orderId, alert, header, items, footerMarkdown, onEdit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecurringOrderDetailsScreenState)) {
            return false;
        }
        RecurringOrderDetailsScreenState recurringOrderDetailsScreenState = (RecurringOrderDetailsScreenState) other;
        return Intrinsics.areEqual(this.orderId, recurringOrderDetailsScreenState.orderId) && Intrinsics.areEqual(this.alert, recurringOrderDetailsScreenState.alert) && Intrinsics.areEqual(this.header, recurringOrderDetailsScreenState.header) && Intrinsics.areEqual(this.items, recurringOrderDetailsScreenState.items) && Intrinsics.areEqual(this.footerMarkdown, recurringOrderDetailsScreenState.footerMarkdown) && Intrinsics.areEqual(this.onEdit, recurringOrderDetailsScreenState.onEdit);
    }

    public int hashCode() {
        int hashCode = this.orderId.hashCode() * 31;
        ProblemAlert problemAlert = this.alert;
        int hashCode2 = (((((hashCode + (problemAlert == null ? 0 : problemAlert.hashCode())) * 31) + this.header.hashCode()) * 31) + this.items.hashCode()) * 31;
        String str = this.footerMarkdown;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.onEdit;
        return hashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "RecurringOrderDetailsScreenState(orderId=" + this.orderId + ", alert=" + this.alert + ", header=" + this.header + ", items=" + this.items + ", footerMarkdown=" + this.footerMarkdown + ", onEdit=" + this.onEdit + ")";
    }

    public RecurringOrderDetailsScreenState(String orderId, ProblemAlert problemAlert, Header header, List<TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction>> items, String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(items, "items");
        this.orderId = orderId;
        this.alert = problemAlert;
        this.header = header;
        this.items = items;
        this.footerMarkdown = str;
        this.onEdit = function0;
    }

    public /* synthetic */ RecurringOrderDetailsScreenState(String str, ProblemAlert problemAlert, Header header, List list, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, problemAlert, header, list, (i & 16) != 0 ? null : str2, function0);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final ProblemAlert getAlert() {
        return this.alert;
    }

    public final Header getHeader() {
        return this.header;
    }

    public final List<TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction>> getItems() {
        return this.items;
    }

    public final String getFooterMarkdown() {
        return this.footerMarkdown;
    }

    public final Function0<Unit> getOnEdit() {
        return this.onEdit;
    }

    /* compiled from: RecurringOrderDetailsScreenState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;", "", "logoUrl", "", "logoPlaceholderRes", "", "instrumentName", "creationDate", "Ljava/time/Instant;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/time/Instant;)V", "getLogoUrl", "()Ljava/lang/String;", "getLogoPlaceholderRes", "()I", "getInstrumentName", "getCreationDate", "()Ljava/time/Instant;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header {
        public static final int $stable = 0;
        private final Instant creationDate;
        private final String instrumentName;
        private final int logoPlaceholderRes;
        private final String logoUrl;

        public static /* synthetic */ Header copy$default(Header header, String str, int i, String str2, Instant instant, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = header.logoUrl;
            }
            if ((i2 & 2) != 0) {
                i = header.logoPlaceholderRes;
            }
            if ((i2 & 4) != 0) {
                str2 = header.instrumentName;
            }
            if ((i2 & 8) != 0) {
                instant = header.creationDate;
            }
            return header.copy(str, i, str2, instant);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLogoUrl() {
            return this.logoUrl;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLogoPlaceholderRes() {
            return this.logoPlaceholderRes;
        }

        /* renamed from: component3, reason: from getter */
        public final String getInstrumentName() {
            return this.instrumentName;
        }

        /* renamed from: component4, reason: from getter */
        public final Instant getCreationDate() {
            return this.creationDate;
        }

        public final Header copy(String logoUrl, int logoPlaceholderRes, String instrumentName, Instant creationDate) {
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            return new Header(logoUrl, logoPlaceholderRes, instrumentName, creationDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.logoUrl, header.logoUrl) && this.logoPlaceholderRes == header.logoPlaceholderRes && Intrinsics.areEqual(this.instrumentName, header.instrumentName) && Intrinsics.areEqual(this.creationDate, header.creationDate);
        }

        public int hashCode() {
            String str = this.logoUrl;
            int hashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.logoPlaceholderRes)) * 31) + this.instrumentName.hashCode()) * 31;
            Instant instant = this.creationDate;
            return hashCode + (instant != null ? instant.hashCode() : 0);
        }

        public String toString() {
            return "Header(logoUrl=" + this.logoUrl + ", logoPlaceholderRes=" + this.logoPlaceholderRes + ", instrumentName=" + this.instrumentName + ", creationDate=" + this.creationDate + ")";
        }

        public Header(String str, int i, String instrumentName, Instant instant) {
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            this.logoUrl = str;
            this.logoPlaceholderRes = i;
            this.instrumentName = instrumentName;
            this.creationDate = instant;
        }

        public final Instant getCreationDate() {
            return this.creationDate;
        }

        public final String getInstrumentName() {
            return this.instrumentName;
        }

        public final int getLogoPlaceholderRes() {
            return this.logoPlaceholderRes;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }
    }

    /* compiled from: RecurringOrderDetailsScreenState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$ProblemAlert;", "", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "messageKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getMessageKey-JxLJQgU", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "copy", "copy-uZEu5bQ", "(Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$ProblemAlert;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProblemAlert {
        public static final int $stable = 0;
        private final String messageKey;
        private final String titleKey;

        public /* synthetic */ ProblemAlert(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        /* renamed from: copy-uZEu5bQ$default, reason: not valid java name */
        public static /* synthetic */ ProblemAlert m20825copyuZEu5bQ$default(ProblemAlert problemAlert, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = problemAlert.titleKey;
            }
            if ((i & 2) != 0) {
                str2 = problemAlert.messageKey;
            }
            return problemAlert.m20828copyuZEu5bQ(str, str2);
        }

        /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
        public final String getTitleKey() {
            return this.titleKey;
        }

        /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
        public final String getMessageKey() {
            return this.messageKey;
        }

        /* renamed from: copy-uZEu5bQ, reason: not valid java name */
        public final ProblemAlert m20828copyuZEu5bQ(String titleKey, String messageKey) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            return new ProblemAlert(titleKey, messageKey, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProblemAlert)) {
                return false;
            }
            ProblemAlert problemAlert = (ProblemAlert) other;
            return MfSSmithersKey.m12706equalsimpl0(this.titleKey, problemAlert.titleKey) && MfSSmithersKey.m12706equalsimpl0(this.messageKey, problemAlert.messageKey);
        }

        public int hashCode() {
            return (MfSSmithersKey.m12707hashCodeimpl(this.titleKey) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.messageKey);
        }

        public String toString() {
            return "ProblemAlert(titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", messageKey=" + MfSSmithersKey.m12708toStringimpl(this.messageKey) + ")";
        }

        private ProblemAlert(String titleKey, String messageKey) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            this.titleKey = titleKey;
            this.messageKey = messageKey;
        }

        /* renamed from: getMessageKey-JxLJQgU, reason: not valid java name */
        public final String m20829getMessageKeyJxLJQgU() {
            return this.messageKey;
        }

        /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
        public final String m20830getTitleKeyJxLJQgU() {
            return this.titleKey;
        }
    }
}
