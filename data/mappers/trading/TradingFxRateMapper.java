package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.FxRateResponse;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.trading.CurrencyExchangeRate;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TradingFxRateMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingFxRateMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "Lcom/moneyfarm/domain/entities/trading/CurrencyExchangeRate;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingFxRateMapper implements Mapper<FxRateResponse, CurrencyExchangeRate> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public CurrencyExchangeRate mapFrom(FxRateResponse from) {
        Currency currency;
        Currency currency2;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String baseCurrency = from.getBaseCurrency();
        Currency[] values = Currency.values();
        int length = values.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            currency = null;
            if (i2 >= length) {
                currency2 = null;
                break;
            }
            currency2 = values[i2];
            Currency currency3 = currency2;
            if (baseCurrency != null && StringsKt.equals(baseCurrency, currency3.getKey(), true)) {
                break;
            }
            i2++;
        }
        Currency currency4 = currency2;
        if (currency4 == null) {
            currency4 = Currency.Undefined;
        }
        Currency currency5 = currency4;
        String quoteCurrency = from.getQuoteCurrency();
        Currency[] values2 = Currency.values();
        int length2 = values2.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            Currency currency6 = values2[i];
            Currency currency7 = currency6;
            if (quoteCurrency != null && StringsKt.equals(quoteCurrency, currency7.getKey(), true)) {
                currency = currency6;
                break;
            }
            i++;
        }
        Currency currency8 = currency;
        if (currency8 == null) {
            currency8 = Currency.Undefined;
        }
        return new CurrencyExchangeRate(id, currency5, currency8, from.getFxRate(), from.getRateTimestamp());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public FxRateResponse mapTo(CurrencyExchangeRate to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new FxRateResponse(to.getId(), to.getSource().getKey(), to.getDestination().getKey(), to.getFxRate(), to.getTimeStamp());
    }
}
