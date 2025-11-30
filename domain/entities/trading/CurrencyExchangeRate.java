package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.domain.entities.portfolio.Currency;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrencyExchangeRate.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/trading/CurrencyExchangeRate;", "", "id", "", "source", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", FirebaseAnalytics.Param.DESTINATION, "fxRate", "", "timeStamp", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lcom/moneyfarm/domain/entities/portfolio/Currency;DLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSource", "()Lcom/moneyfarm/domain/entities/portfolio/Currency;", "getDestination", "getFxRate", "()D", "getTimeStamp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CurrencyExchangeRate {
    private final Currency destination;
    private final double fxRate;
    private final String id;
    private final Currency source;
    private final String timeStamp;

    public static /* synthetic */ CurrencyExchangeRate copy$default(CurrencyExchangeRate currencyExchangeRate, String str, Currency currency, Currency currency2, double d, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = currencyExchangeRate.id;
        }
        if ((i & 2) != 0) {
            currency = currencyExchangeRate.source;
        }
        if ((i & 4) != 0) {
            currency2 = currencyExchangeRate.destination;
        }
        if ((i & 8) != 0) {
            d = currencyExchangeRate.fxRate;
        }
        if ((i & 16) != 0) {
            str2 = currencyExchangeRate.timeStamp;
        }
        String str3 = str2;
        Currency currency3 = currency2;
        return currencyExchangeRate.copy(str, currency, currency3, d, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Currency getSource() {
        return this.source;
    }

    /* renamed from: component3, reason: from getter */
    public final Currency getDestination() {
        return this.destination;
    }

    /* renamed from: component4, reason: from getter */
    public final double getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public final CurrencyExchangeRate copy(String id, Currency source, Currency destination, double fxRate, String timeStamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        return new CurrencyExchangeRate(id, source, destination, fxRate, timeStamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyExchangeRate)) {
            return false;
        }
        CurrencyExchangeRate currencyExchangeRate = (CurrencyExchangeRate) other;
        return Intrinsics.areEqual(this.id, currencyExchangeRate.id) && this.source == currencyExchangeRate.source && this.destination == currencyExchangeRate.destination && Double.compare(this.fxRate, currencyExchangeRate.fxRate) == 0 && Intrinsics.areEqual(this.timeStamp, currencyExchangeRate.timeStamp);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.source.hashCode()) * 31) + this.destination.hashCode()) * 31) + Double.hashCode(this.fxRate)) * 31) + this.timeStamp.hashCode();
    }

    public String toString() {
        return "CurrencyExchangeRate(id=" + this.id + ", source=" + this.source + ", destination=" + this.destination + ", fxRate=" + this.fxRate + ", timeStamp=" + this.timeStamp + ")";
    }

    public CurrencyExchangeRate(String id, Currency source, Currency destination, double d, String timeStamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.fxRate = d;
        this.timeStamp = timeStamp;
    }

    public final Currency getDestination() {
        return this.destination;
    }

    public final double getFxRate() {
        return this.fxRate;
    }

    public final String getId() {
        return this.id;
    }

    public final Currency getSource() {
        return this.source;
    }

    public final String getTimeStamp() {
        return this.timeStamp;
    }
}
