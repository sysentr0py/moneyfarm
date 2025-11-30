package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.TradingCost;
import com.moneyfarm.data.publicApi.trading.TradingCredit;
import com.moneyfarm.data.publicApi.trading.TradingOrder;
import com.moneyfarm.data.publicApi.trading.TradingReservation;
import com.moneyfarm.data.publicApi.trading.TradingSide;
import com.moneyfarm.data.publicApi.trading.TradingType;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.trading.CreditTypeEntity;
import com.moneyfarm.domain.entities.trading.ReservationTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingCostEntity;
import com.moneyfarm.domain.entities.trading.TradingCreditEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderDetailEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingReservationEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TradingOrderMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingOrderMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "marketFeeTypeMapper", "Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;", "tradingAmountMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingOrderMapper implements Mapper<TradingOrder, TradingOrderEntity> {
    private final MarketFeeTypeMapper marketFeeTypeMapper;
    private final TradingAmountMapper tradingAmountMapper;

    /* compiled from: TradingOrderMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TradingSide.values().length];
            try {
                iArr[TradingSide.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingSide.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TradingType.values().length];
            try {
                iArr2[TradingType.Market.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TradingType.Limit.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public TradingOrderMapper(MarketFeeTypeMapper marketFeeTypeMapper, TradingAmountMapper tradingAmountMapper) {
        Intrinsics.checkNotNullParameter(marketFeeTypeMapper, "marketFeeTypeMapper");
        Intrinsics.checkNotNullParameter(tradingAmountMapper, "tradingAmountMapper");
        this.marketFeeTypeMapper = marketFeeTypeMapper;
        this.tradingAmountMapper = tradingAmountMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrderEntity mapFrom(TradingOrder from) {
        TradingStatus tradingStatus;
        TradingSideEntity tradingSideEntity;
        TradingTypeEntity tradingTypeEntity;
        TradingTimeInForce tradingTimeInForce;
        Iterator it;
        ReservationTypeEntity reservationTypeEntity;
        Iterator it2;
        CreditTypeEntity creditTypeEntity;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String instrumentId = from.getInstrumentId();
        String portfolioId = from.getPortfolioId();
        String status = from.getOrderStatus().getStatus();
        TradingStatus[] values = TradingStatus.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                tradingStatus = null;
                break;
            }
            tradingStatus = values[i];
            TradingStatus tradingStatus2 = tradingStatus;
            if (status != null && StringsKt.equals(status, tradingStatus2.getKey(), true)) {
                break;
            }
            i++;
        }
        TradingStatus tradingStatus3 = tradingStatus;
        if (tradingStatus3 == null) {
            tradingStatus3 = TradingStatus.Unknown;
        }
        TradingStatus tradingStatus4 = tradingStatus3;
        TradingOrderDetailEntity mapFrom = new TradingOrderDetailMapper().mapFrom(from.getOrderStatus().getDetails());
        List<TradingCost> costs = from.getOrderStatus().getCosts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(costs, 10));
        for (TradingCost tradingCost : costs) {
            arrayList.add(new TradingCostEntity(this.marketFeeTypeMapper.mapFrom(tradingCost.getType()), tradingCost.getAmount()));
        }
        ArrayList arrayList2 = arrayList;
        List<TradingCredit> credits = from.getOrderStatus().getCredits();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(credits, 10));
        Iterator it3 = credits.iterator();
        while (it3.hasNext()) {
            TradingCredit tradingCredit = (TradingCredit) it3.next();
            String type = tradingCredit.getType();
            CreditTypeEntity[] values2 = CreditTypeEntity.values();
            int length2 = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    it2 = it3;
                    creditTypeEntity = null;
                    break;
                }
                creditTypeEntity = values2[i2];
                CreditTypeEntity creditTypeEntity2 = creditTypeEntity;
                if (type != null) {
                    String key = creditTypeEntity2.getKey();
                    it2 = it3;
                    if (StringsKt.equals(type, key, true)) {
                        break;
                    }
                } else {
                    it2 = it3;
                }
                i2++;
                it3 = it2;
            }
            CreditTypeEntity creditTypeEntity3 = creditTypeEntity;
            if (creditTypeEntity3 == null) {
                creditTypeEntity3 = CreditTypeEntity.Unknown;
            }
            arrayList3.add(new TradingCreditEntity(creditTypeEntity3, tradingCredit.getAmount()));
            it3 = it2;
        }
        ArrayList arrayList4 = arrayList3;
        List<TradingReservation> reservations = from.getOrderStatus().getReservations();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(reservations, 10));
        Iterator it4 = reservations.iterator();
        while (it4.hasNext()) {
            TradingReservation tradingReservation = (TradingReservation) it4.next();
            String type2 = tradingReservation.getType();
            ReservationTypeEntity[] values3 = ReservationTypeEntity.values();
            int length3 = values3.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    it = it4;
                    reservationTypeEntity = null;
                    break;
                }
                reservationTypeEntity = values3[i3];
                ReservationTypeEntity reservationTypeEntity2 = reservationTypeEntity;
                if (type2 != null) {
                    it = it4;
                    if (StringsKt.equals(type2, reservationTypeEntity2.getKey(), true)) {
                        break;
                    }
                } else {
                    it = it4;
                }
                i3++;
                it4 = it;
            }
            ReservationTypeEntity reservationTypeEntity3 = reservationTypeEntity;
            if (reservationTypeEntity3 == null) {
                reservationTypeEntity3 = ReservationTypeEntity.Unknown;
            }
            arrayList5.add(new TradingReservationEntity(reservationTypeEntity3, tradingReservation.getAmount()));
            it4 = it;
        }
        TradingOrderStatusEntity tradingOrderStatusEntity = new TradingOrderStatusEntity(tradingStatus4, mapFrom, arrayList2, arrayList4, arrayList5);
        int i4 = WhenMappings.$EnumSwitchMapping$0[from.getSide().ordinal()];
        if (i4 == 1) {
            tradingSideEntity = TradingSideEntity.Buy;
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            tradingSideEntity = TradingSideEntity.Sell;
        }
        int i5 = WhenMappings.$EnumSwitchMapping$1[from.getType().ordinal()];
        if (i5 == 1) {
            tradingTypeEntity = TradingTypeEntity.Market;
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            tradingTypeEntity = TradingTypeEntity.Limit;
        }
        TradingTypeEntity tradingTypeEntity2 = tradingTypeEntity;
        TradingAmountEntity mapFrom2 = this.tradingAmountMapper.mapFrom(from.getAmount());
        Double limitPrice = from.getLimitPrice();
        String timeInForce = from.getTimeInForce();
        TradingTimeInForce[] values4 = TradingTimeInForce.values();
        int length4 = values4.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length4) {
                tradingTimeInForce = null;
                break;
            }
            tradingTimeInForce = values4[i6];
            TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
            if (timeInForce != null && StringsKt.equals(timeInForce, tradingTimeInForce2.getKey(), true)) {
                break;
            }
            i6++;
        }
        TradingTimeInForce tradingTimeInForce3 = tradingTimeInForce;
        if (tradingTimeInForce3 == null) {
            tradingTimeInForce3 = TradingTimeInForce.Day;
        }
        TradingTimeInForce tradingTimeInForce4 = tradingTimeInForce3;
        Long parseServerDateToLong = MfDateUtils.INSTANCE.parseServerDateToLong(from.getExpiresOn());
        Long valueOf = Long.valueOf(parseServerDateToLong != null ? parseServerDateToLong.longValue() : -1L);
        Long parseServerTimestampToLong = MfDateUtils.INSTANCE.parseServerTimestampToLong(from.getCreatedAt());
        long longValue = parseServerTimestampToLong != null ? parseServerTimestampToLong.longValue() : -1L;
        Long parseServerTimestampToLong2 = MfDateUtils.INSTANCE.parseServerTimestampToLong(from.getUpdatedAt());
        return new TradingOrderEntity(id, instrumentId, portfolioId, tradingOrderStatusEntity, tradingSideEntity, tradingTypeEntity2, mapFrom2, limitPrice, tradingTimeInForce4, valueOf, longValue, parseServerTimestampToLong2 != null ? parseServerTimestampToLong2.longValue() : -1L, from.getFxRate());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrder mapTo(TradingOrderEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalArgumentException("This mapping is not supported");
    }
}
