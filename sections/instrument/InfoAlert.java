package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t\u0082\u0001\u0004\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/InfoAlert;", "", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "descriptionKey", "ctaLabelKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescriptionKey-JxLJQgU", "getCtaLabelKey-JxLJQgU", "title", "", "getTitle", "description", "getDescription", "ctaLabel", "getCtaLabel", "AveragePrice", "OngoingChange", "SSRI", "Generic", "Lcom/moneyfarm/sections/instrument/InfoAlert$AveragePrice;", "Lcom/moneyfarm/sections/instrument/InfoAlert$Generic;", "Lcom/moneyfarm/sections/instrument/InfoAlert$OngoingChange;", "Lcom/moneyfarm/sections/instrument/InfoAlert$SSRI;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class InfoAlert {
    public static final int $stable = 0;
    private final String ctaLabelKey;
    private final String descriptionKey;
    private final String titleKey;

    public /* synthetic */ InfoAlert(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    private InfoAlert(String titleKey, String descriptionKey, String ctaLabelKey) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(ctaLabelKey, "ctaLabelKey");
        this.titleKey = titleKey;
        this.descriptionKey = descriptionKey;
        this.ctaLabelKey = ctaLabelKey;
    }

    /* renamed from: getCtaLabelKey-JxLJQgU, reason: not valid java name and from getter */
    public final String getCtaLabelKey() {
        return this.ctaLabelKey;
    }

    /* renamed from: getDescriptionKey-JxLJQgU, reason: not valid java name and from getter */
    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/InfoAlert$AveragePrice;", "Lcom/moneyfarm/sections/instrument/InfoAlert;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AveragePrice extends InfoAlert {
        public static final int $stable = 0;
        public static final AveragePrice INSTANCE = new AveragePrice();

        private AveragePrice() {
            super(MfSSmithersKey.INSTANCE.m15521xb3876215(), MfSSmithersKey.INSTANCE.m15520xc3615279(), MfSSmithersKey.INSTANCE.m15519xe6a262a1(), null);
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/InfoAlert$OngoingChange;", "Lcom/moneyfarm/sections/instrument/InfoAlert;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class OngoingChange extends InfoAlert {
        public static final int $stable = 0;
        public static final OngoingChange INSTANCE = new OngoingChange();

        private OngoingChange() {
            super(MfSSmithersKey.INSTANCE.m15231getPortfolioAssetsInstrumentOngoingChargeInfoTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15230getPortfolioAssetsInstrumentOngoingChargeInfoDescriptionJxLJQgU(), MfSSmithersKey.INSTANCE.m15229getPortfolioAssetsInstrumentOngoingChargeInfoButtonJxLJQgU(), null);
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/InfoAlert$SSRI;", "Lcom/moneyfarm/sections/instrument/InfoAlert;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SSRI extends InfoAlert {
        public static final int $stable = 0;
        public static final SSRI INSTANCE = new SSRI();

        private SSRI() {
            super(MfSSmithersKey.INSTANCE.m15262getPortfolioAssetsInstrumentRiskInfoTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15261getPortfolioAssetsInstrumentRiskInfoDescriptionJxLJQgU(), MfSSmithersKey.INSTANCE.m15260getPortfolioAssetsInstrumentRiskInfoButtonJxLJQgU(), null);
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/InfoAlert$Generic;", "Lcom/moneyfarm/sections/instrument/InfoAlert;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "descriptionKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Generic extends InfoAlert {
        public static final int $stable = 0;

        public /* synthetic */ Generic(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Generic(String titleKey, String descriptionKey) {
            super(titleKey, descriptionKey, MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), null);
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        }
    }

    public final String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.titleKey, new MfSParam[0]);
    }

    public final String getDescription() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.descriptionKey, new MfSParam[0]);
    }

    public final String getCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.ctaLabelKey, new MfSParam[0]);
    }
}
