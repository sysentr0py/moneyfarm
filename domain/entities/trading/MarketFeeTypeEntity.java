package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketFeeTypeEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "", "<init>", "(Ljava/lang/String;I)V", "StampDuty", "MyStampDuty", "GBStampDuty", "IEStampDuty", "HKStampDuty", "GBPTMLevy", "IEIrishPTML", "ItFinancialTransactionTax", "EsFinancialTransactionTax", "FrFinancialTransactionTax", "BeStockExchangeTax012", "BeStockExchangeTax035", "BeStockExchangeTax132", "ZASecurityTransferTax", "AccruedInterestWithholdingTax", "IssueDiscountWithholdingTax", "TradingFee", "CurrencyConversionFee", "AdvisoryFee", "AccruedInterest", "Unknown", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarketFeeTypeEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketFeeTypeEntity[] $VALUES;
    public static final MarketFeeTypeEntity AccruedInterest;
    public static final MarketFeeTypeEntity AccruedInterestWithholdingTax;
    public static final MarketFeeTypeEntity AdvisoryFee;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final MarketFeeTypeEntity CurrencyConversionFee;
    public static final MarketFeeTypeEntity IssueDiscountWithholdingTax;
    public static final MarketFeeTypeEntity TradingFee;
    public static final MarketFeeTypeEntity Unknown;
    private static final MarketFeeTypeEntity[] WithholdingTaxTypes;
    public static final MarketFeeTypeEntity StampDuty = new MarketFeeTypeEntity("StampDuty", 0);
    public static final MarketFeeTypeEntity MyStampDuty = new MarketFeeTypeEntity("MyStampDuty", 1);
    public static final MarketFeeTypeEntity GBStampDuty = new MarketFeeTypeEntity("GBStampDuty", 2);
    public static final MarketFeeTypeEntity IEStampDuty = new MarketFeeTypeEntity("IEStampDuty", 3);
    public static final MarketFeeTypeEntity HKStampDuty = new MarketFeeTypeEntity("HKStampDuty", 4);
    public static final MarketFeeTypeEntity GBPTMLevy = new MarketFeeTypeEntity("GBPTMLevy", 5);
    public static final MarketFeeTypeEntity IEIrishPTML = new MarketFeeTypeEntity("IEIrishPTML", 6);
    public static final MarketFeeTypeEntity ItFinancialTransactionTax = new MarketFeeTypeEntity("ItFinancialTransactionTax", 7);
    public static final MarketFeeTypeEntity EsFinancialTransactionTax = new MarketFeeTypeEntity("EsFinancialTransactionTax", 8);
    public static final MarketFeeTypeEntity FrFinancialTransactionTax = new MarketFeeTypeEntity("FrFinancialTransactionTax", 9);
    public static final MarketFeeTypeEntity BeStockExchangeTax012 = new MarketFeeTypeEntity("BeStockExchangeTax012", 10);
    public static final MarketFeeTypeEntity BeStockExchangeTax035 = new MarketFeeTypeEntity("BeStockExchangeTax035", 11);
    public static final MarketFeeTypeEntity BeStockExchangeTax132 = new MarketFeeTypeEntity("BeStockExchangeTax132", 12);
    public static final MarketFeeTypeEntity ZASecurityTransferTax = new MarketFeeTypeEntity("ZASecurityTransferTax", 13);

    private static final /* synthetic */ MarketFeeTypeEntity[] $values() {
        return new MarketFeeTypeEntity[]{StampDuty, MyStampDuty, GBStampDuty, IEStampDuty, HKStampDuty, GBPTMLevy, IEIrishPTML, ItFinancialTransactionTax, EsFinancialTransactionTax, FrFinancialTransactionTax, BeStockExchangeTax012, BeStockExchangeTax035, BeStockExchangeTax132, ZASecurityTransferTax, AccruedInterestWithholdingTax, IssueDiscountWithholdingTax, TradingFee, CurrencyConversionFee, AdvisoryFee, AccruedInterest, Unknown};
    }

    public static EnumEntries<MarketFeeTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static MarketFeeTypeEntity valueOf(String str) {
        return (MarketFeeTypeEntity) Enum.valueOf(MarketFeeTypeEntity.class, str);
    }

    public static MarketFeeTypeEntity[] values() {
        return (MarketFeeTypeEntity[]) $VALUES.clone();
    }

    private MarketFeeTypeEntity(String str, int i) {
    }

    static {
        MarketFeeTypeEntity marketFeeTypeEntity = new MarketFeeTypeEntity("AccruedInterestWithholdingTax", 14);
        AccruedInterestWithholdingTax = marketFeeTypeEntity;
        MarketFeeTypeEntity marketFeeTypeEntity2 = new MarketFeeTypeEntity("IssueDiscountWithholdingTax", 15);
        IssueDiscountWithholdingTax = marketFeeTypeEntity2;
        TradingFee = new MarketFeeTypeEntity("TradingFee", 16);
        CurrencyConversionFee = new MarketFeeTypeEntity("CurrencyConversionFee", 17);
        AdvisoryFee = new MarketFeeTypeEntity("AdvisoryFee", 18);
        AccruedInterest = new MarketFeeTypeEntity("AccruedInterest", 19);
        Unknown = new MarketFeeTypeEntity("Unknown", 20);
        MarketFeeTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        WithholdingTaxTypes = new MarketFeeTypeEntity[]{marketFeeTypeEntity, marketFeeTypeEntity2};
    }

    /* compiled from: MarketFeeTypeEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity$Companion;", "", "<init>", "()V", "WithholdingTaxTypes", "", "Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "getWithholdingTaxTypes", "()[Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "[Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MarketFeeTypeEntity[] getWithholdingTaxTypes() {
            return MarketFeeTypeEntity.WithholdingTaxTypes;
        }
    }
}
