package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionDetailsMainScreenState.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002#$B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\fHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState;", "", "header", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel;", "electOptions", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", "narrativeFileUrl", "", "isPastDeadline", "", "<init>", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;Ljava/util/List;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;Ljava/lang/String;Z)V", "getHeader", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;", "getEntries", "()Ljava/util/List;", "getElectOptions", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", "getNarrativeFileUrl", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ElectOptions", "Header", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CorporateActionDetailsMainScreenState {
    public static final int $stable = 0;
    private final ElectOptions electOptions;
    private final List<CorporateActionDetailsEntryUIModel> entries;
    private final Header header;
    private final boolean isPastDeadline;
    private final String narrativeFileUrl;

    public static /* synthetic */ CorporateActionDetailsMainScreenState copy$default(CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState, Header header, List list, ElectOptions electOptions, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            header = corporateActionDetailsMainScreenState.header;
        }
        if ((i & 2) != 0) {
            list = corporateActionDetailsMainScreenState.entries;
        }
        if ((i & 4) != 0) {
            electOptions = corporateActionDetailsMainScreenState.electOptions;
        }
        if ((i & 8) != 0) {
            str = corporateActionDetailsMainScreenState.narrativeFileUrl;
        }
        if ((i & 16) != 0) {
            z = corporateActionDetailsMainScreenState.isPastDeadline;
        }
        boolean z2 = z;
        ElectOptions electOptions2 = electOptions;
        return corporateActionDetailsMainScreenState.copy(header, list, electOptions2, str, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    public final List<CorporateActionDetailsEntryUIModel> component2() {
        return this.entries;
    }

    /* renamed from: component3, reason: from getter */
    public final ElectOptions getElectOptions() {
        return this.electOptions;
    }

    /* renamed from: component4, reason: from getter */
    public final String getNarrativeFileUrl() {
        return this.narrativeFileUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsPastDeadline() {
        return this.isPastDeadline;
    }

    public final CorporateActionDetailsMainScreenState copy(Header header, List<CorporateActionDetailsEntryUIModel> entries, ElectOptions electOptions, String narrativeFileUrl, boolean isPastDeadline) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new CorporateActionDetailsMainScreenState(header, entries, electOptions, narrativeFileUrl, isPastDeadline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionDetailsMainScreenState)) {
            return false;
        }
        CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState = (CorporateActionDetailsMainScreenState) other;
        return Intrinsics.areEqual(this.header, corporateActionDetailsMainScreenState.header) && Intrinsics.areEqual(this.entries, corporateActionDetailsMainScreenState.entries) && Intrinsics.areEqual(this.electOptions, corporateActionDetailsMainScreenState.electOptions) && Intrinsics.areEqual(this.narrativeFileUrl, corporateActionDetailsMainScreenState.narrativeFileUrl) && this.isPastDeadline == corporateActionDetailsMainScreenState.isPastDeadline;
    }

    public int hashCode() {
        int hashCode = ((this.header.hashCode() * 31) + this.entries.hashCode()) * 31;
        ElectOptions electOptions = this.electOptions;
        int hashCode2 = (hashCode + (electOptions == null ? 0 : electOptions.hashCode())) * 31;
        String str = this.narrativeFileUrl;
        return ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isPastDeadline);
    }

    public String toString() {
        return "CorporateActionDetailsMainScreenState(header=" + this.header + ", entries=" + this.entries + ", electOptions=" + this.electOptions + ", narrativeFileUrl=" + this.narrativeFileUrl + ", isPastDeadline=" + this.isPastDeadline + ")";
    }

    public CorporateActionDetailsMainScreenState(Header header, List<CorporateActionDetailsEntryUIModel> entries, ElectOptions electOptions, String str, boolean z) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.header = header;
        this.entries = entries;
        this.electOptions = electOptions;
        this.narrativeFileUrl = str;
        this.isPastDeadline = z;
    }

    public final Header getHeader() {
        return this.header;
    }

    public final List<CorporateActionDetailsEntryUIModel> getEntries() {
        return this.entries;
    }

    public final ElectOptions getElectOptions() {
        return this.electOptions;
    }

    public final String getNarrativeFileUrl() {
        return this.narrativeFileUrl;
    }

    public final boolean isPastDeadline() {
        return this.isPastDeadline;
    }

    /* compiled from: CorporateActionDetailsMainScreenState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", "", "Single", "Multiple", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions$Multiple;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions$Single;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ElectOptions {

        /* compiled from: CorporateActionDetailsMainScreenState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions$Single;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", "portfolioId", "", "option", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;)V", "getPortfolioId", "()Ljava/lang/String;", "getOption", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Single implements ElectOptions {
            public static final int $stable = 0;
            private final CorporateActionElectOptionUIModel option;
            private final String portfolioId;

            public static /* synthetic */ Single copy$default(Single single, String str, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = single.portfolioId;
                }
                if ((i & 2) != 0) {
                    corporateActionElectOptionUIModel = single.option;
                }
                return single.copy(str, corporateActionElectOptionUIModel);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            /* renamed from: component2, reason: from getter */
            public final CorporateActionElectOptionUIModel getOption() {
                return this.option;
            }

            public final Single copy(String portfolioId, CorporateActionElectOptionUIModel option) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(option, "option");
                return new Single(portfolioId, option);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Single)) {
                    return false;
                }
                Single single = (Single) other;
                return Intrinsics.areEqual(this.portfolioId, single.portfolioId) && Intrinsics.areEqual(this.option, single.option);
            }

            public int hashCode() {
                return (this.portfolioId.hashCode() * 31) + this.option.hashCode();
            }

            public String toString() {
                return "Single(portfolioId=" + this.portfolioId + ", option=" + this.option + ")";
            }

            public Single(String portfolioId, CorporateActionElectOptionUIModel option) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(option, "option");
                this.portfolioId = portfolioId;
                this.option = option;
            }

            public final CorporateActionElectOptionUIModel getOption() {
                return this.option;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }
        }

        /* compiled from: CorporateActionDetailsMainScreenState.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0002¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions$Multiple;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", RRWebOptionsEvent.EVENT_TAG, "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionPortfolioElectOptionsUIModel;", "constructor-impl", "(Ljava/util/List;)Ljava/util/List;", "getOptions", "()Ljava/util/List;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/util/List;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/util/List;)I", "toString", "", "toString-impl", "(Ljava/util/List;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class Multiple implements ElectOptions {
            private final List<CorporateActionPortfolioElectOptionsUIModel> options;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Multiple m19097boximpl(List list) {
                return new Multiple(list);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static List<? extends CorporateActionPortfolioElectOptionsUIModel> m19098constructorimpl(List<CorporateActionPortfolioElectOptionsUIModel> options) {
                Intrinsics.checkNotNullParameter(options, "options");
                return options;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19099equalsimpl(List<? extends CorporateActionPortfolioElectOptionsUIModel> list, Object obj) {
                return (obj instanceof Multiple) && Intrinsics.areEqual(list, ((Multiple) obj).getOptions());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19100equalsimpl0(List<? extends CorporateActionPortfolioElectOptionsUIModel> list, List<? extends CorporateActionPortfolioElectOptionsUIModel> list2) {
                return Intrinsics.areEqual(list, list2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19101hashCodeimpl(List<? extends CorporateActionPortfolioElectOptionsUIModel> list) {
                return list.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19102toStringimpl(List<? extends CorporateActionPortfolioElectOptionsUIModel> list) {
                return "Multiple(options=" + list + ")";
            }

            public boolean equals(Object obj) {
                return m19099equalsimpl(this.options, obj);
            }

            public int hashCode() {
                return m19101hashCodeimpl(this.options);
            }

            public String toString() {
                return m19102toStringimpl(this.options);
            }

            /* renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ List getOptions() {
                return this.options;
            }

            private /* synthetic */ Multiple(List list) {
                this.options = list;
            }

            public final List<CorporateActionPortfolioElectOptionsUIModel> getOptions() {
                return this.options;
            }
        }
    }

    /* compiled from: CorporateActionDetailsMainScreenState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;", "", "logoUrl", "", "logoPlaceholderRes", "", "instrumentName", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "isin", "etpType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;)V", "getLogoUrl", "()Ljava/lang/String;", "getLogoPlaceholderRes", "()I", "getInstrumentName", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getIsin", "getEtpType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header {
        public static final int $stable = 0;
        private final AssetTypeEntity assetType;
        private final DetailedInstrumentEntity.EtpType etpType;
        private final String instrumentName;
        private final String isin;
        private final int logoPlaceholderRes;
        private final String logoUrl;

        public static /* synthetic */ Header copy$default(Header header, String str, int i, String str2, AssetTypeEntity assetTypeEntity, String str3, DetailedInstrumentEntity.EtpType etpType, int i2, Object obj) {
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
                assetTypeEntity = header.assetType;
            }
            if ((i2 & 16) != 0) {
                str3 = header.isin;
            }
            if ((i2 & 32) != 0) {
                etpType = header.etpType;
            }
            String str4 = str3;
            DetailedInstrumentEntity.EtpType etpType2 = etpType;
            return header.copy(str, i, str2, assetTypeEntity, str4, etpType2);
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
        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        /* renamed from: component5, reason: from getter */
        public final String getIsin() {
            return this.isin;
        }

        /* renamed from: component6, reason: from getter */
        public final DetailedInstrumentEntity.EtpType getEtpType() {
            return this.etpType;
        }

        public final Header copy(String logoUrl, int logoPlaceholderRes, String instrumentName, AssetTypeEntity assetType, String isin, DetailedInstrumentEntity.EtpType etpType) {
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            Intrinsics.checkNotNullParameter(isin, "isin");
            return new Header(logoUrl, logoPlaceholderRes, instrumentName, assetType, isin, etpType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.logoUrl, header.logoUrl) && this.logoPlaceholderRes == header.logoPlaceholderRes && Intrinsics.areEqual(this.instrumentName, header.instrumentName) && this.assetType == header.assetType && Intrinsics.areEqual(this.isin, header.isin) && this.etpType == header.etpType;
        }

        public int hashCode() {
            String str = this.logoUrl;
            int hashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.logoPlaceholderRes)) * 31) + this.instrumentName.hashCode()) * 31) + this.assetType.hashCode()) * 31) + this.isin.hashCode()) * 31;
            DetailedInstrumentEntity.EtpType etpType = this.etpType;
            return hashCode + (etpType != null ? etpType.hashCode() : 0);
        }

        public String toString() {
            return "Header(logoUrl=" + this.logoUrl + ", logoPlaceholderRes=" + this.logoPlaceholderRes + ", instrumentName=" + this.instrumentName + ", assetType=" + this.assetType + ", isin=" + this.isin + ", etpType=" + this.etpType + ")";
        }

        public Header(String str, int i, String instrumentName, AssetTypeEntity assetType, String isin, DetailedInstrumentEntity.EtpType etpType) {
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            Intrinsics.checkNotNullParameter(isin, "isin");
            this.logoUrl = str;
            this.logoPlaceholderRes = i;
            this.instrumentName = instrumentName;
            this.assetType = assetType;
            this.isin = isin;
            this.etpType = etpType;
        }

        public /* synthetic */ Header(String str, int i, String str2, AssetTypeEntity assetTypeEntity, String str3, DetailedInstrumentEntity.EtpType etpType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, assetTypeEntity, str3, (i2 & 32) != 0 ? null : etpType);
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final int getLogoPlaceholderRes() {
            return this.logoPlaceholderRes;
        }

        public final String getInstrumentName() {
            return this.instrumentName;
        }

        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        public final String getIsin() {
            return this.isin;
        }

        public final DetailedInstrumentEntity.EtpType getEtpType() {
            return this.etpType;
        }
    }
}
