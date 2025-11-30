package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketFeeType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/MarketFeeType;", "", "<init>", "(Ljava/lang/String;I)V", "StampDuty", "MyStampDuty", "GBStampDuty", "IEStampDuty", "HKStampDuty", "GBPTMLevy", "IEIrishPTML", "ItFinancialTransactionTax", "EsFinancialTransactionTax", "FrFinancialTransactionTax", "BeStockExchangeTax012", "BeStockExchangeTax035", "BeStockExchangeTax132", "ZASecurityTransferTax", "AccruedInterestWithholdingTax", "IssueDiscountWithholdingTax", "TradingFee", "CurrencyConversionFee", "AdvisoryFee", "AccruedInterest", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarketFeeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketFeeType[] $VALUES;

    @SerializedName("stamp-duty")
    @SerialName("stamp-duty")
    public static final MarketFeeType StampDuty = new MarketFeeType("StampDuty", 0);

    @SerializedName("my-stamp-duty")
    @SerialName("my-stamp-duty")
    public static final MarketFeeType MyStampDuty = new MarketFeeType("MyStampDuty", 1);

    @SerializedName("gb-stamp-duty")
    @SerialName("gb-stamp-duty")
    public static final MarketFeeType GBStampDuty = new MarketFeeType("GBStampDuty", 2);

    @SerializedName("ie-stamp-duty")
    @SerialName("ie-stamp-duty")
    public static final MarketFeeType IEStampDuty = new MarketFeeType("IEStampDuty", 3);

    @SerializedName("hk-stamp-duty")
    @SerialName("hk-stamp-duty")
    public static final MarketFeeType HKStampDuty = new MarketFeeType("HKStampDuty", 4);

    @SerializedName("gb-panel-of-takeovers-and-mergers-levy")
    @SerialName("gb-panel-of-takeovers-and-mergers-levy")
    public static final MarketFeeType GBPTMLevy = new MarketFeeType("GBPTMLevy", 5);

    @SerializedName("ie-irish-takeover-panel-levy")
    @SerialName("ie-irish-takeover-panel-levy")
    public static final MarketFeeType IEIrishPTML = new MarketFeeType("IEIrishPTML", 6);

    @SerializedName("it-financial-transaction-tax")
    @SerialName("it-financial-transaction-tax")
    public static final MarketFeeType ItFinancialTransactionTax = new MarketFeeType("ItFinancialTransactionTax", 7);

    @SerializedName("es-financial-transaction-tax")
    @SerialName("es-financial-transaction-tax")
    public static final MarketFeeType EsFinancialTransactionTax = new MarketFeeType("EsFinancialTransactionTax", 8);

    @SerializedName("fr-financial-transaction-tax")
    @SerialName("fr-financial-transaction-tax")
    public static final MarketFeeType FrFinancialTransactionTax = new MarketFeeType("FrFinancialTransactionTax", 9);

    @SerializedName("be-stock-exchange-tax-012")
    @SerialName("be-stock-exchange-tax-012")
    public static final MarketFeeType BeStockExchangeTax012 = new MarketFeeType("BeStockExchangeTax012", 10);

    @SerializedName("be-stock-exchange-tax-035")
    @SerialName("be-stock-exchange-tax-035")
    public static final MarketFeeType BeStockExchangeTax035 = new MarketFeeType("BeStockExchangeTax035", 11);

    @SerializedName("be-stock-exchange-tax-132")
    @SerialName("be-stock-exchange-tax-132")
    public static final MarketFeeType BeStockExchangeTax132 = new MarketFeeType("BeStockExchangeTax132", 12);

    @SerializedName("za-securities-transfer-tax")
    @SerialName("za-securities-transfer-tax")
    public static final MarketFeeType ZASecurityTransferTax = new MarketFeeType("ZASecurityTransferTax", 13);

    @SerializedName("accrued-interest-withholding-tax")
    @SerialName("accrued-interest-withholding-tax")
    public static final MarketFeeType AccruedInterestWithholdingTax = new MarketFeeType("AccruedInterestWithholdingTax", 14);

    @SerializedName("issue-discount-withholding-tax")
    @SerialName("issue-discount-withholding-tax")
    public static final MarketFeeType IssueDiscountWithholdingTax = new MarketFeeType("IssueDiscountWithholdingTax", 15);

    @SerializedName("trading-fee")
    @SerialName("trading-fee")
    public static final MarketFeeType TradingFee = new MarketFeeType("TradingFee", 16);

    @SerializedName("currency-conversion-fee")
    @SerialName("currency-conversion-fee")
    public static final MarketFeeType CurrencyConversionFee = new MarketFeeType("CurrencyConversionFee", 17);

    @SerializedName("advisory-fee")
    @SerialName("advisory-fee")
    public static final MarketFeeType AdvisoryFee = new MarketFeeType("AdvisoryFee", 18);

    @SerializedName("accrued-interest")
    @SerialName("accrued-interest")
    public static final MarketFeeType AccruedInterest = new MarketFeeType("AccruedInterest", 19);

    private static final /* synthetic */ MarketFeeType[] $values() {
        return new MarketFeeType[]{StampDuty, MyStampDuty, GBStampDuty, IEStampDuty, HKStampDuty, GBPTMLevy, IEIrishPTML, ItFinancialTransactionTax, EsFinancialTransactionTax, FrFinancialTransactionTax, BeStockExchangeTax012, BeStockExchangeTax035, BeStockExchangeTax132, ZASecurityTransferTax, AccruedInterestWithholdingTax, IssueDiscountWithholdingTax, TradingFee, CurrencyConversionFee, AdvisoryFee, AccruedInterest};
    }

    public static EnumEntries<MarketFeeType> getEntries() {
        return $ENTRIES;
    }

    public static MarketFeeType valueOf(String str) {
        return (MarketFeeType) Enum.valueOf(MarketFeeType.class, str);
    }

    public static MarketFeeType[] values() {
        return (MarketFeeType[]) $VALUES.clone();
    }

    private MarketFeeType(String str, int i) {
    }

    static {
        MarketFeeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
