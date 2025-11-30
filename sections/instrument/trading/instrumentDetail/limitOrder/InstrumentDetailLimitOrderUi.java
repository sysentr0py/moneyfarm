package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailLimitOrderViewModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderUi;", "", "isBond", "", InstrumentTradingActivity.INITIAL_LIMIT_PRICE, "Ljava/math/BigDecimal;", "title", "", "latestPriceFormatted", "description", "limitPrice", "inputErrorMessage", "instrumentCurrency", "<init>", "(ZLjava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getInitialLimitPrice", "()Ljava/math/BigDecimal;", "getTitle", "()Ljava/lang/String;", "getLatestPriceFormatted", "getDescription", "getLimitPrice", "getInputErrorMessage", "getInstrumentCurrency", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class InstrumentDetailLimitOrderUi {
    public static final int $stable = 8;
    private final String description;
    private final BigDecimal initialLimitPrice;
    private final String inputErrorMessage;
    private final String instrumentCurrency;
    private final boolean isBond;
    private final String latestPriceFormatted;
    private final BigDecimal limitPrice;
    private final String title;

    public static /* synthetic */ InstrumentDetailLimitOrderUi copy$default(InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, boolean z, BigDecimal bigDecimal, String str, String str2, String str3, BigDecimal bigDecimal2, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            z = instrumentDetailLimitOrderUi.isBond;
        }
        if ((i & 2) != 0) {
            bigDecimal = instrumentDetailLimitOrderUi.initialLimitPrice;
        }
        if ((i & 4) != 0) {
            str = instrumentDetailLimitOrderUi.title;
        }
        if ((i & 8) != 0) {
            str2 = instrumentDetailLimitOrderUi.latestPriceFormatted;
        }
        if ((i & 16) != 0) {
            str3 = instrumentDetailLimitOrderUi.description;
        }
        if ((i & 32) != 0) {
            bigDecimal2 = instrumentDetailLimitOrderUi.limitPrice;
        }
        if ((i & 64) != 0) {
            str4 = instrumentDetailLimitOrderUi.inputErrorMessage;
        }
        if ((i & 128) != 0) {
            str5 = instrumentDetailLimitOrderUi.instrumentCurrency;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        BigDecimal bigDecimal3 = bigDecimal2;
        return instrumentDetailLimitOrderUi.copy(z, bigDecimal, str, str2, str8, bigDecimal3, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsBond() {
        return this.isBond;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getInitialLimitPrice() {
        return this.initialLimitPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLatestPriceFormatted() {
        return this.latestPriceFormatted;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component7, reason: from getter */
    public final String getInputErrorMessage() {
        return this.inputErrorMessage;
    }

    /* renamed from: component8, reason: from getter */
    public final String getInstrumentCurrency() {
        return this.instrumentCurrency;
    }

    public final InstrumentDetailLimitOrderUi copy(boolean isBond, BigDecimal initialLimitPrice, String title, String latestPriceFormatted, String description, BigDecimal limitPrice, String inputErrorMessage, String instrumentCurrency) {
        Intrinsics.checkNotNullParameter(initialLimitPrice, "initialLimitPrice");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(latestPriceFormatted, "latestPriceFormatted");
        Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
        return new InstrumentDetailLimitOrderUi(isBond, initialLimitPrice, title, latestPriceFormatted, description, limitPrice, inputErrorMessage, instrumentCurrency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentDetailLimitOrderUi)) {
            return false;
        }
        InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi = (InstrumentDetailLimitOrderUi) other;
        return this.isBond == instrumentDetailLimitOrderUi.isBond && Intrinsics.areEqual(this.initialLimitPrice, instrumentDetailLimitOrderUi.initialLimitPrice) && Intrinsics.areEqual(this.title, instrumentDetailLimitOrderUi.title) && Intrinsics.areEqual(this.latestPriceFormatted, instrumentDetailLimitOrderUi.latestPriceFormatted) && Intrinsics.areEqual(this.description, instrumentDetailLimitOrderUi.description) && Intrinsics.areEqual(this.limitPrice, instrumentDetailLimitOrderUi.limitPrice) && Intrinsics.areEqual(this.inputErrorMessage, instrumentDetailLimitOrderUi.inputErrorMessage) && Intrinsics.areEqual(this.instrumentCurrency, instrumentDetailLimitOrderUi.instrumentCurrency);
    }

    public int hashCode() {
        int hashCode = ((((((Boolean.hashCode(this.isBond) * 31) + this.initialLimitPrice.hashCode()) * 31) + this.title.hashCode()) * 31) + this.latestPriceFormatted.hashCode()) * 31;
        String str = this.description;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.limitPrice.hashCode()) * 31;
        String str2 = this.inputErrorMessage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instrumentCurrency;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentDetailLimitOrderUi(isBond=" + this.isBond + ", initialLimitPrice=" + this.initialLimitPrice + ", title=" + this.title + ", latestPriceFormatted=" + this.latestPriceFormatted + ", description=" + this.description + ", limitPrice=" + this.limitPrice + ", inputErrorMessage=" + this.inputErrorMessage + ", instrumentCurrency=" + this.instrumentCurrency + ")";
    }

    public InstrumentDetailLimitOrderUi(boolean z, BigDecimal initialLimitPrice, String title, String latestPriceFormatted, String str, BigDecimal limitPrice, String str2, String str3) {
        Intrinsics.checkNotNullParameter(initialLimitPrice, "initialLimitPrice");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(latestPriceFormatted, "latestPriceFormatted");
        Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
        this.isBond = z;
        this.initialLimitPrice = initialLimitPrice;
        this.title = title;
        this.latestPriceFormatted = latestPriceFormatted;
        this.description = str;
        this.limitPrice = limitPrice;
        this.inputErrorMessage = str2;
        this.instrumentCurrency = str3;
    }

    public final boolean isBond() {
        return this.isBond;
    }

    public final BigDecimal getInitialLimitPrice() {
        return this.initialLimitPrice;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getLatestPriceFormatted() {
        return this.latestPriceFormatted;
    }

    public final String getDescription() {
        return this.description;
    }

    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    public final String getInputErrorMessage() {
        return this.inputErrorMessage;
    }

    public final String getInstrumentCurrency() {
        return this.instrumentCurrency;
    }
}
