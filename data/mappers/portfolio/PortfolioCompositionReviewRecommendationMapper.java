package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCompositionReviewRecommendationMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionReviewRecommendationMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionReviewRecommendationMapper$Percentages;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "Percentages", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioCompositionReviewRecommendationMapper implements Mapper<Percentages, PortfolioCompositionEntity> {

    /* compiled from: PortfolioCompositionReviewRecommendationMapper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionReviewRecommendationMapper$Percentages;", "", "bondsPercentage", "", "equitiesPercentage", "otherPercentage", "cashPercentage", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "getBondsPercentage", "()Ljava/lang/Number;", "getEquitiesPercentage", "getOtherPercentage", "getCashPercentage", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Percentages {
        private final Number bondsPercentage;
        private final Number cashPercentage;
        private final Number equitiesPercentage;
        private final Number otherPercentage;

        public Percentages() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Percentages copy$default(Percentages percentages, Number number, Number number2, Number number3, Number number4, int i, Object obj) {
            if ((i & 1) != 0) {
                number = percentages.bondsPercentage;
            }
            if ((i & 2) != 0) {
                number2 = percentages.equitiesPercentage;
            }
            if ((i & 4) != 0) {
                number3 = percentages.otherPercentage;
            }
            if ((i & 8) != 0) {
                number4 = percentages.cashPercentage;
            }
            return percentages.copy(number, number2, number3, number4);
        }

        /* renamed from: component1, reason: from getter */
        public final Number getBondsPercentage() {
            return this.bondsPercentage;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getEquitiesPercentage() {
            return this.equitiesPercentage;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getOtherPercentage() {
            return this.otherPercentage;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getCashPercentage() {
            return this.cashPercentage;
        }

        public final Percentages copy(Number bondsPercentage, Number equitiesPercentage, Number otherPercentage, Number cashPercentage) {
            return new Percentages(bondsPercentage, equitiesPercentage, otherPercentage, cashPercentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Percentages)) {
                return false;
            }
            Percentages percentages = (Percentages) other;
            return Intrinsics.areEqual(this.bondsPercentage, percentages.bondsPercentage) && Intrinsics.areEqual(this.equitiesPercentage, percentages.equitiesPercentage) && Intrinsics.areEqual(this.otherPercentage, percentages.otherPercentage) && Intrinsics.areEqual(this.cashPercentage, percentages.cashPercentage);
        }

        public int hashCode() {
            Number number = this.bondsPercentage;
            int hashCode = (number == null ? 0 : number.hashCode()) * 31;
            Number number2 = this.equitiesPercentage;
            int hashCode2 = (hashCode + (number2 == null ? 0 : number2.hashCode())) * 31;
            Number number3 = this.otherPercentage;
            int hashCode3 = (hashCode2 + (number3 == null ? 0 : number3.hashCode())) * 31;
            Number number4 = this.cashPercentage;
            return hashCode3 + (number4 != null ? number4.hashCode() : 0);
        }

        public String toString() {
            return "Percentages(bondsPercentage=" + this.bondsPercentage + ", equitiesPercentage=" + this.equitiesPercentage + ", otherPercentage=" + this.otherPercentage + ", cashPercentage=" + this.cashPercentage + ")";
        }

        public Percentages(Number number, Number number2, Number number3, Number number4) {
            this.bondsPercentage = number;
            this.equitiesPercentage = number2;
            this.otherPercentage = number3;
            this.cashPercentage = number4;
        }

        public /* synthetic */ Percentages(Number number, Number number2, Number number3, Number number4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : number, (i & 2) != 0 ? null : number2, (i & 4) != 0 ? null : number3, (i & 8) != 0 ? null : number4);
        }

        public final Number getBondsPercentage() {
            return this.bondsPercentage;
        }

        public final Number getCashPercentage() {
            return this.cashPercentage;
        }

        public final Number getEquitiesPercentage() {
            return this.equitiesPercentage;
        }

        public final Number getOtherPercentage() {
            return this.otherPercentage;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioCompositionEntity mapFrom(Percentages from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        BigDecimal bigDecimal = ZERO;
        PortfolioCompositionEntity.Asset[] assetArr = new PortfolioCompositionEntity.Asset[4];
        Number bondsPercentage = from.getBondsPercentage();
        assetArr[0] = bondsPercentage != null ? new PortfolioCompositionEntity.Asset("cash-and-short-term-government-bonds", "01", bondsPercentage.floatValue(), bondsPercentage, CollectionsKt.emptyList()) : null;
        Number equitiesPercentage = from.getEquitiesPercentage();
        assetArr[1] = equitiesPercentage != null ? new PortfolioCompositionEntity.Asset("developed-markets-equity", "06", equitiesPercentage.floatValue(), equitiesPercentage, CollectionsKt.emptyList()) : null;
        Number otherPercentage = from.getOtherPercentage();
        assetArr[2] = otherPercentage != null ? new PortfolioCompositionEntity.Asset(Request.JsonKeys.OTHER, "10", otherPercentage.floatValue(), otherPercentage, CollectionsKt.emptyList()) : null;
        Number cashPercentage = from.getCashPercentage();
        assetArr[3] = cashPercentage != null ? new PortfolioCompositionEntity.Asset(InvestmentStyleKt.CASH_KEY, "09", cashPercentage.floatValue(), cashPercentage, CollectionsKt.emptyList()) : null;
        return new PortfolioCompositionEntity(bigDecimal, CollectionsKt.listOfNotNull((Object[]) assetArr));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Percentages mapTo(PortfolioCompositionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not implemented");
    }
}
