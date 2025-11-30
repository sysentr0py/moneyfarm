package com.moneyfarm.sections.certificates.shared.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.FeatureList;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetCertificateFeaturesUseCase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/shared/interactors/GetCertificateFeaturesUseCase;", "", "<init>", "()V", "invoke", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "instrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GetCertificateFeaturesUseCase {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public final List<FeatureList.Item> invoke(DetailedInstrumentEntity instrumentEntity) {
        Intrinsics.checkNotNullParameter(instrumentEntity, "instrumentEntity");
        DetailedInstrumentEntity.Detail details = instrumentEntity.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            List createListBuilder = CollectionsKt.createListBuilder();
            Companion companion = INSTANCE;
            DetailedInstrumentEntity.Detail.Bond bond = (DetailedInstrumentEntity.Detail.Bond) details;
            FeatureList.Item interestRateAdvantage = companion.getInterestRateAdvantage(bond);
            if (interestRateAdvantage != null) {
                createListBuilder.add(interestRateAdvantage);
            }
            FeatureList.Item advantageForBond = companion.getAdvantageForBond(bond);
            if (advantageForBond != null) {
                createListBuilder.add(advantageForBond);
            }
            if (Intrinsics.areEqual(bond.getProtection(), 1.0f)) {
                createListBuilder.add(companion.getCapitalProtection100());
            }
            return CollectionsKt.build(createListBuilder);
        }
        if (details instanceof DetailedInstrumentEntity.Detail.Certificate) {
            List createListBuilder2 = CollectionsKt.createListBuilder();
            Companion companion2 = INSTANCE;
            DetailedInstrumentEntity.Detail.Certificate certificate = (DetailedInstrumentEntity.Detail.Certificate) details;
            FeatureList.Item advantageForCertificate = companion2.getAdvantageForCertificate(certificate.getCertificateType());
            if (advantageForCertificate != null) {
                createListBuilder2.add(advantageForCertificate);
            }
            if (Intrinsics.areEqual(certificate.getProtection(), 1.0f)) {
                createListBuilder2.add(companion2.getCapitalProtection100());
            }
            return CollectionsKt.build(createListBuilder2);
        }
        if (!(details instanceof DetailedInstrumentEntity.Detail.Etp) && !(details instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(details, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.emptyList();
    }

    /* compiled from: GetCertificateFeaturesUseCase.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0017R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/certificates/shared/interactors/GetCertificateFeaturesUseCase$Companion;", "", "<init>", "()V", "IncomeGenerating", "Lcom/moneyfarm/ui/FeatureList$Item;", "getIncomeGenerating", "()Lcom/moneyfarm/ui/FeatureList$Item;", "IncomeAccumulation", "getIncomeAccumulation", "DynamicAccumulation", "getDynamicAccumulation", "FixedIncome", "getFixedIncome", "VariableIncome", "getVariableIncome", "CapitalProtection100", "getCapitalProtection100", "getAdvantageForCertificate", "productType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "getAdvantageForBond", "bondDetails", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond;", "getInterestRateAdvantage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: GetCertificateFeaturesUseCase.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[DetailedInstrumentEntity.InstrumentProductType.values().length];
                try {
                    iArr[DetailedInstrumentEntity.InstrumentProductType.INCOME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DetailedInstrumentEntity.InstrumentProductType.GROWTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[DetailedInstrumentEntity.CouponType.values().length];
                try {
                    iArr2[DetailedInstrumentEntity.CouponType.RECURRING_COUPON.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[DetailedInstrumentEntity.CouponType.ONE_OFF_COUPON.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[DetailedInstrumentEntity.CouponType.ZERO_COUPON.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[DetailedInstrumentEntity.CouponType.UNKNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeatureList.Item getIncomeGenerating() {
            return new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16110getProductDetailGsFeatureIncomeGeneratingTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16109getProductDetailGsFeatureIncomeGeneratingDescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("calendar-03"), null, 20, null);
        }

        public final FeatureList.Item getIncomeAccumulation() {
            return new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16108getProductDetailGsFeatureIncomeAccumulationTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16107getProductDetailGsFeatureIncomeAccumulationDescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("calendar-03"), null, 20, null);
        }

        public final FeatureList.Item getDynamicAccumulation() {
            return new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16104getProductDetailGsFeatureDynamicAccumulationTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16103getProductDetailGsFeatureDynamicAccumulationDescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("calendar-03"), null, 20, null);
        }

        public final FeatureList.Item getFixedIncome() {
            return new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16106getProductDetailGsFeatureFixedIncomeTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16105getProductDetailGsFeatureFixedIncomeDescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("money-add-01"), null, 20, null);
        }

        public final FeatureList.Item getVariableIncome() {
            return new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16114getProductDetailGsFeatureVariableIncomeTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16113getProductDetailGsFeatureVariableIncomeDescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("money-add-01"), null, 20, null);
        }

        public final FeatureList.Item getCapitalProtection100() {
            return new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16112getProductDetailGsFeatureProtectionTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16111getProductDetailGsFeatureProtectionDescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("shield-01"), null, 20, null);
        }

        public final FeatureList.Item getAdvantageForCertificate(DetailedInstrumentEntity.InstrumentProductType productType) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
            if (i == 1) {
                return getIncomeGenerating();
            }
            if (i == 2) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final FeatureList.Item getAdvantageForBond(DetailedInstrumentEntity.Detail.Bond bondDetails) {
            Intrinsics.checkNotNullParameter(bondDetails, "bondDetails");
            int i = WhenMappings.$EnumSwitchMapping$1[bondDetails.getCouponType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return getIncomeAccumulation();
                }
                if (i == 3 || i == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            DetailedInstrumentEntity.InterestType interestType = bondDetails.getInterestType();
            Boolean valueOf = interestType != null ? Boolean.valueOf(interestType.isDynamicRate()) : null;
            if (Intrinsics.areEqual((Object) valueOf, (Object) true)) {
                return getDynamicAccumulation();
            }
            if (Intrinsics.areEqual((Object) valueOf, (Object) false)) {
                return getIncomeGenerating();
            }
            if (valueOf == null) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final FeatureList.Item getInterestRateAdvantage(DetailedInstrumentEntity.Detail.Bond bondDetails) {
            Intrinsics.checkNotNullParameter(bondDetails, "bondDetails");
            DetailedInstrumentEntity.InterestType interestType = bondDetails.getInterestType();
            Boolean valueOf = interestType != null ? Boolean.valueOf(interestType.isDynamicRate()) : null;
            if (Intrinsics.areEqual((Object) valueOf, (Object) true)) {
                return getVariableIncome();
            }
            if (Intrinsics.areEqual((Object) valueOf, (Object) false)) {
                return getFixedIncome();
            }
            if (valueOf == null) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
