package com.moneyfarm.sections.wizard.components.portfolioPreview.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CostsAndChargesWrapper.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020$X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/utils/CostsAndChargesWrapper;", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "modelPortfolioId", "", "costsAndCharges", "", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item;", "staticFees", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;)V", "serviceOngoingCharge", "getServiceOngoingCharge", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item;", "productOngoingCharge", "getProductOngoingCharge", "productTransactionCost", "getProductTransactionCost", "serviceGlobalCustody", "getServiceGlobalCustody", "serviceWealthPlatform", "getServiceWealthPlatform", "allCostsAndCharges", "getAllCostsAndCharges", "()Ljava/util/List;", "staticCustodyFee", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "getStaticCustodyFee", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "totalChargeLabel", "getTotalChargeLabel", "()Ljava/lang/String;", "app_playStoreRelease", "staticCustodyRate", "", "globalCustodyAmount", "ongoingChargeAmount"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CostsAndChargesWrapper {
    public static final int $stable = 8;
    private final List<PortfolioRecommendationsCostsAndChargesEntity.Item> allCostsAndCharges;
    private final PortfolioRecommendationsCostsAndChargesEntity.Item productOngoingCharge;
    private final PortfolioRecommendationsCostsAndChargesEntity.Item productTransactionCost;
    private final PortfolioRecommendationsCostsAndChargesEntity.Item serviceGlobalCustody;
    private final PortfolioRecommendationsCostsAndChargesEntity.Item serviceOngoingCharge;
    private final PortfolioRecommendationsCostsAndChargesEntity.Item serviceWealthPlatform;
    private final StaticFeesEntity.Custody staticCustodyFee;

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CostsAndChargesWrapper(PlatformEntity platform, String str, List<PortfolioRecommendationsCostsAndChargesEntity.Item> list, StaticFeesEntity staticFeesEntity) {
        PortfolioRecommendationsCostsAndChargesEntity.Item item;
        PortfolioRecommendationsCostsAndChargesEntity.Item item2;
        PortfolioRecommendationsCostsAndChargesEntity.Item item3;
        PortfolioRecommendationsCostsAndChargesEntity.Item item4;
        PortfolioRecommendationsCostsAndChargesEntity.Item item5;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(platform, "platform");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj5 = null;
                    break;
                }
                obj5 = it.next();
                PortfolioRecommendationsCostsAndChargesEntity.Item item6 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj5;
                if (item6.getCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Service && item6.getSubCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.OngoingCharge && Intrinsics.areEqual(item6.getModelPortfolioId(), str)) {
                    break;
                }
            }
            item = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj5;
        } else {
            item = null;
        }
        this.serviceOngoingCharge = item;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj4 = null;
                    break;
                }
                obj4 = it2.next();
                PortfolioRecommendationsCostsAndChargesEntity.Item item7 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj4;
                if (item7.getCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Product && item7.getSubCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.OngoingCharge && Intrinsics.areEqual(item7.getModelPortfolioId(), str)) {
                    break;
                }
            }
            item2 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj4;
        } else {
            item2 = null;
        }
        this.productOngoingCharge = item2;
        if (list != null) {
            Iterator<T> it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it3.next();
                PortfolioRecommendationsCostsAndChargesEntity.Item item8 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj3;
                if (item8.getCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Product && item8.getSubCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.TransactionCost && Intrinsics.areEqual(item8.getModelPortfolioId(), str)) {
                    break;
                }
            }
            item3 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj3;
        } else {
            item3 = null;
        }
        this.productTransactionCost = item3;
        if (list != null) {
            List<PortfolioRecommendationsCostsAndChargesEntity.Item> list2 = platform == PlatformEntity.GB ? list : null;
            if (list2 != null) {
                Iterator<T> it4 = list2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it4.next();
                    PortfolioRecommendationsCostsAndChargesEntity.Item item9 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj2;
                    if (item9.getCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Service && item9.getSubCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.GlobalCustody && Intrinsics.areEqual(item9.getModelPortfolioId(), str)) {
                        break;
                    }
                }
                item4 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj2;
                this.serviceGlobalCustody = item4;
                if (list != null) {
                    list = platform != PlatformEntity.IT ? null : list;
                    if (list != null) {
                        Iterator<T> it5 = list.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it5.next();
                            PortfolioRecommendationsCostsAndChargesEntity.Item item10 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj;
                            if (item10.getCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Service && item10.getSubCategory() == PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.WealthPlatform && Intrinsics.areEqual(item10.getModelPortfolioId(), str)) {
                                break;
                            }
                        }
                        item5 = (PortfolioRecommendationsCostsAndChargesEntity.Item) obj;
                        this.serviceWealthPlatform = item5;
                        this.allCostsAndCharges = CollectionsKt.listOfNotNull((Object[]) new PortfolioRecommendationsCostsAndChargesEntity.Item[]{this.serviceOngoingCharge, this.productOngoingCharge, this.productTransactionCost, this.serviceGlobalCustody, item5});
                        this.staticCustodyFee = staticFeesEntity != null ? staticFeesEntity.getCustody() : null;
                    }
                }
                item5 = null;
                this.serviceWealthPlatform = item5;
                this.allCostsAndCharges = CollectionsKt.listOfNotNull((Object[]) new PortfolioRecommendationsCostsAndChargesEntity.Item[]{this.serviceOngoingCharge, this.productOngoingCharge, this.productTransactionCost, this.serviceGlobalCustody, item5});
                this.staticCustodyFee = staticFeesEntity != null ? staticFeesEntity.getCustody() : null;
            }
        }
        item4 = null;
        this.serviceGlobalCustody = item4;
        if (list != null) {
        }
        item5 = null;
        this.serviceWealthPlatform = item5;
        this.allCostsAndCharges = CollectionsKt.listOfNotNull((Object[]) new PortfolioRecommendationsCostsAndChargesEntity.Item[]{this.serviceOngoingCharge, this.productOngoingCharge, this.productTransactionCost, this.serviceGlobalCustody, item5});
        this.staticCustodyFee = staticFeesEntity != null ? staticFeesEntity.getCustody() : null;
    }

    public final PortfolioRecommendationsCostsAndChargesEntity.Item getServiceOngoingCharge() {
        return this.serviceOngoingCharge;
    }

    public final PortfolioRecommendationsCostsAndChargesEntity.Item getProductOngoingCharge() {
        return this.productOngoingCharge;
    }

    public final PortfolioRecommendationsCostsAndChargesEntity.Item getProductTransactionCost() {
        return this.productTransactionCost;
    }

    public final PortfolioRecommendationsCostsAndChargesEntity.Item getServiceGlobalCustody() {
        return this.serviceGlobalCustody;
    }

    public final PortfolioRecommendationsCostsAndChargesEntity.Item getServiceWealthPlatform() {
        return this.serviceWealthPlatform;
    }

    public final List<PortfolioRecommendationsCostsAndChargesEntity.Item> getAllCostsAndCharges() {
        return this.allCostsAndCharges;
    }

    public final StaticFeesEntity.Custody getStaticCustodyFee() {
        return this.staticCustodyFee;
    }

    public final String getTotalChargeLabel() {
        String yearlyPercentage;
        String str;
        String m12700smithersCeaDx_A;
        String monthlyAmount;
        String m12700smithersCeaDx_A2;
        BigDecimal percentage;
        BigDecimal percentage2;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.utils.CostsAndChargesWrapper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                double _get_totalChargeLabel_$lambda$17$lambda$7;
                _get_totalChargeLabel_$lambda$17$lambda$7 = CostsAndChargesWrapper._get_totalChargeLabel_$lambda$17$lambda$7(CostsAndChargesWrapper.this);
                return Double.valueOf(_get_totalChargeLabel_$lambda$17$lambda$7);
            }
        });
        PortfolioRecommendationsCostsAndChargesEntity.Item item = this.serviceGlobalCustody;
        double d = 0.0d;
        double doubleValue = (item == null || (percentage2 = item.getPercentage()) == null) ? 0.0d : percentage2.doubleValue();
        PortfolioRecommendationsCostsAndChargesEntity.Item item2 = this.serviceOngoingCharge;
        if (item2 != null && (percentage = item2.getPercentage()) != null) {
            d = percentage.doubleValue();
        }
        Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.utils.CostsAndChargesWrapper$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                double _get_totalChargeLabel_$lambda$17$lambda$9;
                _get_totalChargeLabel_$lambda$17$lambda$9 = CostsAndChargesWrapper._get_totalChargeLabel_$lambda$17$lambda$9(CostsAndChargesWrapper.this);
                return Double.valueOf(_get_totalChargeLabel_$lambda$17$lambda$9);
            }
        });
        Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.utils.CostsAndChargesWrapper$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                double _get_totalChargeLabel_$lambda$17$lambda$11;
                _get_totalChargeLabel_$lambda$17$lambda$11 = CostsAndChargesWrapper._get_totalChargeLabel_$lambda$17$lambda$11(CostsAndChargesWrapper.this);
                return Double.valueOf(_get_totalChargeLabel_$lambda$17$lambda$11);
            }
        });
        if (this.staticCustodyFee == null || doubleValue <= _get_totalChargeLabel_$lambda$17$lambda$8(lazy)) {
            yearlyPercentage = CostsAndChargesWrapperKt.yearlyPercentage(d + doubleValue);
            str = yearlyPercentage.length() > 0 ? yearlyPercentage : null;
            return (str == null || (m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17829getWizardComponentPortfolioPreviewFeesDetailYearJxLJQgU(), new MfSParam(MfSParam.Key.YearlyPercentageFee.INSTANCE, str))) == null) ? "" : m12700smithersCeaDx_A;
        }
        monthlyAmount = CostsAndChargesWrapperKt.monthlyAmount(_get_totalChargeLabel_$lambda$17$lambda$12(lazy3) + _get_totalChargeLabel_$lambda$17$lambda$10(lazy2));
        str = monthlyAmount.length() > 0 ? monthlyAmount : null;
        return (str == null || (m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17828getWizardComponentPortfolioPreviewFeesDetailMonthJxLJQgU(), new MfSParam(MfSParam.Key.MonthlyFee.INSTANCE, str))) == null) ? "" : m12700smithersCeaDx_A2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _get_totalChargeLabel_$lambda$17$lambda$7(CostsAndChargesWrapper costsAndChargesWrapper) {
        Double rate;
        StaticFeesEntity.Custody custody = costsAndChargesWrapper.staticCustodyFee;
        if (custody == null || (rate = custody.getRate()) == null) {
            return 0.0d;
        }
        return rate.doubleValue();
    }

    private static final double _get_totalChargeLabel_$lambda$17$lambda$8(Lazy<Double> lazy) {
        return lazy.getValue().doubleValue();
    }

    private static final double _get_totalChargeLabel_$lambda$17$lambda$10(Lazy<Double> lazy) {
        return lazy.getValue().doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _get_totalChargeLabel_$lambda$17$lambda$9(CostsAndChargesWrapper costsAndChargesWrapper) {
        BigDecimal amount;
        PortfolioRecommendationsCostsAndChargesEntity.Item item = costsAndChargesWrapper.serviceGlobalCustody;
        if (item == null || (amount = item.getAmount()) == null) {
            return 0.0d;
        }
        return amount.doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _get_totalChargeLabel_$lambda$17$lambda$11(CostsAndChargesWrapper costsAndChargesWrapper) {
        BigDecimal amount;
        PortfolioRecommendationsCostsAndChargesEntity.Item item = costsAndChargesWrapper.serviceOngoingCharge;
        if (item == null || (amount = item.getAmount()) == null) {
            return 0.0d;
        }
        return amount.doubleValue();
    }

    private static final double _get_totalChargeLabel_$lambda$17$lambda$12(Lazy<Double> lazy) {
        return lazy.getValue().doubleValue();
    }
}
