package com.moneyfarm.data.mappers.recommendations;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsCostsAndChargesMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsCostsAndChargesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioRecommendationsCostsAndChargesMapper implements Mapper<PortfolioRecommendationsCostsAndCharges, PortfolioRecommendationsCostsAndChargesEntity> {

    /* compiled from: PortfolioRecommendationsCostsAndChargesMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PortfolioRecommendationsCostsAndCharges.Currency.values().length];
            try {
                iArr[PortfolioRecommendationsCostsAndCharges.Currency.EUR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioRecommendationsCostsAndCharges.Currency.GBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioRecommendationsCostsAndCharges.Item.Category.values().length];
            try {
                iArr2[PortfolioRecommendationsCostsAndCharges.Item.Category.Service.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PortfolioRecommendationsCostsAndCharges.Item.Category.Product.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioRecommendationsCostsAndCharges.Item.SubCategory.values().length];
            try {
                iArr3[PortfolioRecommendationsCostsAndCharges.Item.SubCategory.GlobalCustody.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[PortfolioRecommendationsCostsAndCharges.Item.SubCategory.OngoingCharge.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PortfolioRecommendationsCostsAndCharges.Item.SubCategory.TransactionCost.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[PortfolioRecommendationsCostsAndCharges.Item.SubCategory.WealthPlatform.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioRecommendationsCostsAndChargesEntity mapFrom(PortfolioRecommendationsCostsAndCharges from) {
        Currency currency;
        PortfolioRecommendationsCostsAndChargesEntity.Item.Category category;
        PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory subCategory;
        Intrinsics.checkNotNullParameter(from, "from");
        PortfolioRecommendationsCostsAndCharges.Currency currency2 = from.getCurrency();
        int i = currency2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[currency2.ordinal()];
        if (i == -1) {
            currency = Currency.Undefined;
        } else if (i == 1) {
            currency = Currency.EUR;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            currency = Currency.GBP;
        }
        List<PortfolioRecommendationsCostsAndCharges.Item> costsAndCharges = from.getCostsAndCharges();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(costsAndCharges, 10));
        for (PortfolioRecommendationsCostsAndCharges.Item item : costsAndCharges) {
            String modelPortfolioId = item.getModelPortfolioId();
            String period = item.getPeriod();
            PortfolioRecommendationsCostsAndCharges.Item.Category category2 = item.getCategory();
            int i2 = category2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[category2.ordinal()];
            if (i2 == -1) {
                category = PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Undefined;
            } else if (i2 == 1) {
                category = PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Service;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                category = PortfolioRecommendationsCostsAndChargesEntity.Item.Category.Product;
            }
            PortfolioRecommendationsCostsAndCharges.Item.SubCategory subCategory2 = item.getSubCategory();
            int i3 = subCategory2 == null ? -1 : WhenMappings.$EnumSwitchMapping$2[subCategory2.ordinal()];
            if (i3 == -1) {
                subCategory = PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.Undefined;
            } else if (i3 == 1) {
                subCategory = PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.GlobalCustody;
            } else if (i3 == 2) {
                subCategory = PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.OngoingCharge;
            } else if (i3 == 3) {
                subCategory = PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.TransactionCost;
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                subCategory = PortfolioRecommendationsCostsAndChargesEntity.Item.SubCategory.WealthPlatform;
            }
            arrayList.add(new PortfolioRecommendationsCostsAndChargesEntity.Item(modelPortfolioId, period, category, subCategory, item.getAmount(), item.getPercentage()));
        }
        return new PortfolioRecommendationsCostsAndChargesEntity(currency, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioRecommendationsCostsAndCharges mapTo(PortfolioRecommendationsCostsAndChargesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The PortfolioRecommendationsCostsAndChargesMapper doesn't support this mapping direction");
    }
}
