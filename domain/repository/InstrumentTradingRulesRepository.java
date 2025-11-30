package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: InstrumentTradingRulesRepository.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\tH&R \u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;", "", "rulesFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "getRulesFlow", "()Lkotlinx/coroutines/flow/Flow;", "setBaseData", "", "data", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$BaseTradingData;", "setTradingConfig", "config", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;", "retry", "Rules", "TradingConfig", "BaseTradingData", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface InstrumentTradingRulesRepository {
    Flow<LiveDataResult<Rules>> getRulesFlow();

    void retry();

    void setBaseData(BaseTradingData data);

    void setTradingConfig(TradingConfig config);

    /* compiled from: InstrumentTradingRulesRepository.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "", "Simple", "Detailed", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules$Detailed;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules$Simple;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Rules {

        /* compiled from: InstrumentTradingRulesRepository.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules$Simple;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "tradableCash", "Ljava/math/BigDecimal;", "constructor-impl", "(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", "getTradableCash", "()Ljava/math/BigDecimal;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/math/BigDecimal;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/math/BigDecimal;)I", "toString", "", "toString-impl", "(Ljava/math/BigDecimal;)Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes9.dex */
        public static final class Simple implements Rules {
            private final BigDecimal tradableCash;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Simple m11254boximpl(BigDecimal bigDecimal) {
                return new Simple(bigDecimal);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static BigDecimal m11255constructorimpl(BigDecimal tradableCash) {
                Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
                return tradableCash;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m11256equalsimpl(BigDecimal bigDecimal, Object obj) {
                return (obj instanceof Simple) && Intrinsics.areEqual(bigDecimal, ((Simple) obj).m11260unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m11257equalsimpl0(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
                return Intrinsics.areEqual(bigDecimal, bigDecimal2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m11258hashCodeimpl(BigDecimal bigDecimal) {
                return bigDecimal.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m11259toStringimpl(BigDecimal bigDecimal) {
                return "Simple(tradableCash=" + bigDecimal + ")";
            }

            public boolean equals(Object obj) {
                return m11256equalsimpl(this.tradableCash, obj);
            }

            public int hashCode() {
                return m11258hashCodeimpl(this.tradableCash);
            }

            public String toString() {
                return m11259toStringimpl(this.tradableCash);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ BigDecimal m11260unboximpl() {
                return this.tradableCash;
            }

            private /* synthetic */ Simple(BigDecimal bigDecimal) {
                this.tradableCash = bigDecimal;
            }

            public final BigDecimal getTradableCash() {
                return this.tradableCash;
            }
        }

        /* compiled from: InstrumentTradingRulesRepository.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules$Detailed;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "rulesEntity", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "constructor-impl", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;)Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "getRulesEntity", "()Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;)Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes9.dex */
        public static final class Detailed implements Rules {
            private final InstrumentTradingRulesEntity rulesEntity;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Detailed m11247boximpl(InstrumentTradingRulesEntity instrumentTradingRulesEntity) {
                return new Detailed(instrumentTradingRulesEntity);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static InstrumentTradingRulesEntity m11248constructorimpl(InstrumentTradingRulesEntity rulesEntity) {
                Intrinsics.checkNotNullParameter(rulesEntity, "rulesEntity");
                return rulesEntity;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m11249equalsimpl(InstrumentTradingRulesEntity instrumentTradingRulesEntity, Object obj) {
                return (obj instanceof Detailed) && Intrinsics.areEqual(instrumentTradingRulesEntity, ((Detailed) obj).m11253unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m11250equalsimpl0(InstrumentTradingRulesEntity instrumentTradingRulesEntity, InstrumentTradingRulesEntity instrumentTradingRulesEntity2) {
                return Intrinsics.areEqual(instrumentTradingRulesEntity, instrumentTradingRulesEntity2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m11251hashCodeimpl(InstrumentTradingRulesEntity instrumentTradingRulesEntity) {
                return instrumentTradingRulesEntity.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m11252toStringimpl(InstrumentTradingRulesEntity instrumentTradingRulesEntity) {
                return "Detailed(rulesEntity=" + instrumentTradingRulesEntity + ")";
            }

            public boolean equals(Object obj) {
                return m11249equalsimpl(this.rulesEntity, obj);
            }

            public int hashCode() {
                return m11251hashCodeimpl(this.rulesEntity);
            }

            public String toString() {
                return m11252toStringimpl(this.rulesEntity);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ InstrumentTradingRulesEntity m11253unboximpl() {
                return this.rulesEntity;
            }

            private /* synthetic */ Detailed(InstrumentTradingRulesEntity instrumentTradingRulesEntity) {
                this.rulesEntity = instrumentTradingRulesEntity;
            }

            public final InstrumentTradingRulesEntity getRulesEntity() {
                return this.rulesEntity;
            }
        }
    }

    /* compiled from: InstrumentTradingRulesRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;", "", "amountType", "Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "getAmountType", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "Market", "Limit", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig$Limit;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig$Market;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface TradingConfig {
        TradingAmountTypeEntity getAmountType();

        /* compiled from: InstrumentTradingRulesRepository.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig$Market;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;", "amountType", "Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "constructor-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;)Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "getAmountType", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;)Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes9.dex */
        public static final class Market implements TradingConfig {
            private final TradingAmountTypeEntity amountType;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Market m11261boximpl(TradingAmountTypeEntity tradingAmountTypeEntity) {
                return new Market(tradingAmountTypeEntity);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static TradingAmountTypeEntity m11262constructorimpl(TradingAmountTypeEntity amountType) {
                Intrinsics.checkNotNullParameter(amountType, "amountType");
                return amountType;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m11263equalsimpl(TradingAmountTypeEntity tradingAmountTypeEntity, Object obj) {
                return (obj instanceof Market) && tradingAmountTypeEntity == ((Market) obj).m11267unboximpl();
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m11264equalsimpl0(TradingAmountTypeEntity tradingAmountTypeEntity, TradingAmountTypeEntity tradingAmountTypeEntity2) {
                return tradingAmountTypeEntity == tradingAmountTypeEntity2;
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m11265hashCodeimpl(TradingAmountTypeEntity tradingAmountTypeEntity) {
                return tradingAmountTypeEntity.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m11266toStringimpl(TradingAmountTypeEntity tradingAmountTypeEntity) {
                return "Market(amountType=" + tradingAmountTypeEntity + ")";
            }

            public boolean equals(Object obj) {
                return m11263equalsimpl(this.amountType, obj);
            }

            public int hashCode() {
                return m11265hashCodeimpl(this.amountType);
            }

            public String toString() {
                return m11266toStringimpl(this.amountType);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ TradingAmountTypeEntity m11267unboximpl() {
                return this.amountType;
            }

            private /* synthetic */ Market(TradingAmountTypeEntity tradingAmountTypeEntity) {
                this.amountType = tradingAmountTypeEntity;
            }

            @Override // com.moneyfarm.domain.repository.InstrumentTradingRulesRepository.TradingConfig
            public TradingAmountTypeEntity getAmountType() {
                return this.amountType;
            }
        }

        /* compiled from: InstrumentTradingRulesRepository.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig$Limit;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;", "limitPrice", "Ljava/math/BigDecimal;", "amountType", "Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "<init>", "(Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;)V", "getLimitPrice", "()Ljava/math/BigDecimal;", "getAmountType", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Limit implements TradingConfig {
            private final TradingAmountTypeEntity amountType;
            private final BigDecimal limitPrice;

            public static /* synthetic */ Limit copy$default(Limit limit, BigDecimal bigDecimal, TradingAmountTypeEntity tradingAmountTypeEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = limit.limitPrice;
                }
                if ((i & 2) != 0) {
                    tradingAmountTypeEntity = limit.amountType;
                }
                return limit.copy(bigDecimal, tradingAmountTypeEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getLimitPrice() {
                return this.limitPrice;
            }

            /* renamed from: component2, reason: from getter */
            public final TradingAmountTypeEntity getAmountType() {
                return this.amountType;
            }

            public final Limit copy(BigDecimal limitPrice, TradingAmountTypeEntity amountType) {
                Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
                Intrinsics.checkNotNullParameter(amountType, "amountType");
                return new Limit(limitPrice, amountType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Limit)) {
                    return false;
                }
                Limit limit = (Limit) other;
                return Intrinsics.areEqual(this.limitPrice, limit.limitPrice) && this.amountType == limit.amountType;
            }

            public int hashCode() {
                return (this.limitPrice.hashCode() * 31) + this.amountType.hashCode();
            }

            public String toString() {
                return "Limit(limitPrice=" + this.limitPrice + ", amountType=" + this.amountType + ")";
            }

            public Limit(BigDecimal limitPrice, TradingAmountTypeEntity amountType) {
                Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
                Intrinsics.checkNotNullParameter(amountType, "amountType");
                this.limitPrice = limitPrice;
                this.amountType = amountType;
            }

            @Override // com.moneyfarm.domain.repository.InstrumentTradingRulesRepository.TradingConfig
            public TradingAmountTypeEntity getAmountType() {
                return this.amountType;
            }

            public final BigDecimal getLimitPrice() {
                return this.limitPrice;
            }
        }
    }

    /* compiled from: InstrumentTradingRulesRepository.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$BaseTradingData;", "", "portfolioId", "", "instrumentId", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "orderCadence", "Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getOrderCadence", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class BaseTradingData {
        private final String instrumentId;
        private final TradingOrderCadenceEntity orderCadence;
        private final String portfolioId;
        private final TradingSideEntity side;

        public static /* synthetic */ BaseTradingData copy$default(BaseTradingData baseTradingData, String str, String str2, TradingSideEntity tradingSideEntity, TradingOrderCadenceEntity tradingOrderCadenceEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                str = baseTradingData.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = baseTradingData.instrumentId;
            }
            if ((i & 4) != 0) {
                tradingSideEntity = baseTradingData.side;
            }
            if ((i & 8) != 0) {
                tradingOrderCadenceEntity = baseTradingData.orderCadence;
            }
            return baseTradingData.copy(str, str2, tradingSideEntity, tradingOrderCadenceEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component3, reason: from getter */
        public final TradingSideEntity getSide() {
            return this.side;
        }

        /* renamed from: component4, reason: from getter */
        public final TradingOrderCadenceEntity getOrderCadence() {
            return this.orderCadence;
        }

        public final BaseTradingData copy(String portfolioId, String instrumentId, TradingSideEntity side, TradingOrderCadenceEntity orderCadence) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
            return new BaseTradingData(portfolioId, instrumentId, side, orderCadence);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaseTradingData)) {
                return false;
            }
            BaseTradingData baseTradingData = (BaseTradingData) other;
            return Intrinsics.areEqual(this.portfolioId, baseTradingData.portfolioId) && Intrinsics.areEqual(this.instrumentId, baseTradingData.instrumentId) && this.side == baseTradingData.side && this.orderCadence == baseTradingData.orderCadence;
        }

        public int hashCode() {
            return (((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.side.hashCode()) * 31) + this.orderCadence.hashCode();
        }

        public String toString() {
            return "BaseTradingData(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", side=" + this.side + ", orderCadence=" + this.orderCadence + ")";
        }

        public BaseTradingData(String portfolioId, String instrumentId, TradingSideEntity side, TradingOrderCadenceEntity orderCadence) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
            this.portfolioId = portfolioId;
            this.instrumentId = instrumentId;
            this.side = side;
            this.orderCadence = orderCadence;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final TradingOrderCadenceEntity getOrderCadence() {
            return this.orderCadence;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final TradingSideEntity getSide() {
            return this.side;
        }
    }
}
