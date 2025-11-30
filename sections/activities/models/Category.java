package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfSSmithersKey;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Category.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010=\u001a\u00020\u0004X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b>\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<¨\u0006?"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Category;", "Ljava/io/Serializable;", "", "entryTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/ds/IconInterface;)V", "getEntryTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", Profile.DEFAULT_PROFILE_NAME, "AdvisoryFee", "BeStockExchangeTax012", "BeStockExchangeTax035", "BeStockExchangeTax132", "BondAccruedInterest", "BondCoupon", "BonusPayment", "CurrencyConversionFee", "CustodyFee", "CapitalGainTax", "CapitalGainTaxRefund", "Deposit", "Disinvestment", "Dividend", "DividendsTax", "DividendsTaxRefund", "Fee", "FeeRefund", "GBPTMLevy", "GBStampDuty", "GlobalCustodyFee", "HKStampDuty", "IEIrishPTML", "IEStampDuty", "ItFinancialTransactionTax", "EsFinancialTransactionTax", "FrFinancialTransactionTax", "Investment", "FinalMaturity", "PartialMaturity", "EarlyMaturity", "MyStampDuty", "StampDutyTax", "StampDutyTaxRefund", "UpFrontFee", "Trade", "AssetTransferIn", "AssetTransferOut", "CorporateAction", "TradingFees", "WealthPlatformFee", "Withdrawal", "WithholdingAccruedInterestTax", "WithholdingCouponTax", "WithholdingIssueDiscountTax", "ZASecurityTransferTax", "detailsTitle", "getDetailsTitle-JxLJQgU", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class Category implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Category[] $VALUES;
    private final String detailsTitle;
    private final String entryTitle;
    private final IconInterface icon;
    public static final Category Default = new Category(Profile.DEFAULT_PROFILE_NAME, 0, MfSSmithersKey.INSTANCE.m12854getActivityCategoryDefaultJxLJQgU(), HugeIcons.INSTANCE.getIcon("file-unknown"));
    public static final Category AdvisoryFee = new Category("AdvisoryFee", 1, MfSSmithersKey.INSTANCE.m12841getActivityCategoryAdvisoryFeeJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category BeStockExchangeTax012 = new Category("BeStockExchangeTax012", 2, MfSSmithersKey.INSTANCE.m12876getActivityCategoryTaxBeStockEchange012JxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category BeStockExchangeTax035 = new Category("BeStockExchangeTax035", 3, MfSSmithersKey.INSTANCE.m12877getActivityCategoryTaxBeStockEchange035JxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category BeStockExchangeTax132 = new Category("BeStockExchangeTax132", 4, MfSSmithersKey.INSTANCE.m12878getActivityCategoryTaxBeStockEchange132JxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category BondAccruedInterest = new Category("BondAccruedInterest", 5, MfSSmithersKey.INSTANCE.m12847getActivityCategoryBondAccruedInterestJxLJQgU(), HugeIcons.INSTANCE.getIcon("coins-01"));
    public static final Category BondCoupon = new Category("BondCoupon", 6, MfSSmithersKey.INSTANCE.m12848getActivityCategoryBondCouponJxLJQgU(), HugeIcons.INSTANCE.getIcon("coins-01"));
    public static final Category BonusPayment = new Category("BonusPayment", 7, MfSSmithersKey.INSTANCE.m12849getActivityCategoryBonusPaymentJxLJQgU(), HugeIcons.INSTANCE.getIcon("coins-01"));
    public static final Category CurrencyConversionFee = new Category("CurrencyConversionFee", 8, MfSSmithersKey.INSTANCE.m12852getActivityCategoryCurrencyConversionFeeJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category CustodyFee = new Category("CustodyFee", 9, MfSSmithersKey.INSTANCE.m12853getActivityCategoryCustodyFeeJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category CapitalGainTax = new Category("CapitalGainTax", 10, MfSSmithersKey.INSTANCE.m12879getActivityCategoryTaxCapitalgainJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category CapitalGainTaxRefund = new Category("CapitalGainTaxRefund", 11, MfSSmithersKey.INSTANCE.m12880getActivityCategoryTaxCapitalgainRefundJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category Deposit = new Category("Deposit", 12, MfSSmithersKey.INSTANCE.m12855getActivityCategoryDepositJxLJQgU(), HugeIcons.INSTANCE.getIcon("money-add-01"));
    public static final Category Disinvestment = new Category("Disinvestment", 13, MfSSmithersKey.INSTANCE.m12856getActivityCategoryDisinvestmentJxLJQgU(), HugeIcons.INSTANCE.getIcon("money-remove-01"));
    public static final Category Dividend = new Category("Dividend", 14, MfSSmithersKey.INSTANCE.m12857getActivityCategoryDividendJxLJQgU(), HugeIcons.INSTANCE.getIcon("coins-01"));
    public static final Category DividendsTax = new Category("DividendsTax", 15, MfSSmithersKey.INSTANCE.m12881getActivityCategoryTaxDividendsJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category DividendsTaxRefund = new Category("DividendsTaxRefund", 16, MfSSmithersKey.INSTANCE.m12882getActivityCategoryTaxDividendsRefundJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category Fee = new Category("Fee", 17, MfSSmithersKey.INSTANCE.m12874getActivityCategoryPortfolioCostJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category FeeRefund = new Category("FeeRefund", 18, MfSSmithersKey.INSTANCE.m12875getActivityCategoryPortfolioCostRefundJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category GBPTMLevy = new Category("GBPTMLevy", 19, MfSSmithersKey.INSTANCE.m12894getActivityCategoryTaxUkptmLevyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category GBStampDuty = new Category("GBStampDuty", 20, MfSSmithersKey.INSTANCE.m12893getActivityCategoryTaxUkStampOfDutyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category GlobalCustodyFee = new Category("GlobalCustodyFee", 21, MfSSmithersKey.INSTANCE.m12868getActivityCategoryGlobalCustodyFeeJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category HKStampDuty = new Category("HKStampDuty", 22, MfSSmithersKey.INSTANCE.m12885getActivityCategoryTaxHkgStampOfDutyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category IEIrishPTML = new Category("IEIrishPTML", 23, MfSSmithersKey.INSTANCE.m12887getActivityCategoryTaxIeptmLevyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category IEStampDuty = new Category("IEStampDuty", 24, MfSSmithersKey.INSTANCE.m12886getActivityCategoryTaxIeStampOfDutyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category ItFinancialTransactionTax = new Category("ItFinancialTransactionTax", 25, MfSSmithersKey.INSTANCE.m12888getActivityCategoryTaxItFTTtaxationJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category EsFinancialTransactionTax = new Category("EsFinancialTransactionTax", 26, MfSSmithersKey.INSTANCE.m12883getActivityCategoryTaxEsFTTtaxationJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category FrFinancialTransactionTax = new Category("FrFinancialTransactionTax", 27, MfSSmithersKey.INSTANCE.m12884getActivityCategoryTaxFrFTTtaxationJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category Investment = new Category("Investment", 28, MfSSmithersKey.INSTANCE.m12869getActivityCategoryInvestmentJxLJQgU(), HugeIcons.INSTANCE.getIcon("payment-success-01"));
    public static final Category FinalMaturity = new Category("FinalMaturity", 29) { // from class: com.moneyfarm.sections.activities.models.Category.FinalMaturity
        private final String detailsTitle;

        {
            String m12866getActivityCategoryFinalMaturityJxLJQgU = MfSSmithersKey.INSTANCE.m12866getActivityCategoryFinalMaturityJxLJQgU();
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-03");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.detailsTitle = MfSSmithersKey.INSTANCE.m12915getActivityDetailFinalMaturityTitleJxLJQgU();
        }

        @Override // com.moneyfarm.sections.activities.models.Category
        /* renamed from: getDetailsTitle-JxLJQgU, reason: from getter */
        public String getDetailsTitle() {
            return this.detailsTitle;
        }
    };
    public static final Category PartialMaturity = new Category("PartialMaturity", 30) { // from class: com.moneyfarm.sections.activities.models.Category.PartialMaturity
        private final String detailsTitle;

        {
            String m12873getActivityCategoryPartialMaturityJxLJQgU = MfSSmithersKey.INSTANCE.m12873getActivityCategoryPartialMaturityJxLJQgU();
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-03");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.detailsTitle = MfSSmithersKey.INSTANCE.m12925getActivityDetailPartialMaturityTitleJxLJQgU();
        }

        @Override // com.moneyfarm.sections.activities.models.Category
        /* renamed from: getDetailsTitle-JxLJQgU, reason: from getter */
        public String getDetailsTitle() {
            return this.detailsTitle;
        }
    };
    public static final Category EarlyMaturity = new Category("EarlyMaturity", 31) { // from class: com.moneyfarm.sections.activities.models.Category.EarlyMaturity
        private final String detailsTitle;

        {
            String m12858getActivityCategoryEarlyMaturityJxLJQgU = MfSSmithersKey.INSTANCE.m12858getActivityCategoryEarlyMaturityJxLJQgU();
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-03");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.detailsTitle = MfSSmithersKey.INSTANCE.m12911getActivityDetailEarlyMaturityTitleJxLJQgU();
        }

        @Override // com.moneyfarm.sections.activities.models.Category
        /* renamed from: getDetailsTitle-JxLJQgU, reason: from getter */
        public String getDetailsTitle() {
            return this.detailsTitle;
        }
    };
    public static final Category MyStampDuty = new Category("MyStampDuty", 32, MfSSmithersKey.INSTANCE.m12889getActivityCategoryTaxMyStampOfDutyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category StampDutyTax = new Category("StampDutyTax", 33, MfSSmithersKey.INSTANCE.m12891getActivityCategoryTaxStampdutyJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category StampDutyTaxRefund = new Category("StampDutyTaxRefund", 34, MfSSmithersKey.INSTANCE.m12892getActivityCategoryTaxStampdutyRefundJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category UpFrontFee = new Category("UpFrontFee", 35, MfSSmithersKey.INSTANCE.m12900getActivityCategoryUpfrontfeeJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category Trade = new Category("Trade", 36, MfSSmithersKey.INSTANCE.m12898getActivityCategoryTradeJxLJQgU(), HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"));
    public static final Category AssetTransferIn = new Category("AssetTransferIn", 37) { // from class: com.moneyfarm.sections.activities.models.Category.AssetTransferIn
        private final String detailsTitle;

        {
            String m12842getActivityCategoryAssetTransferInJxLJQgU = MfSSmithersKey.INSTANCE.m12842getActivityCategoryAssetTransferInJxLJQgU();
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("telegram");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.detailsTitle = MfSSmithersKey.INSTANCE.m12843getActivityCategoryAssetTransferInTitleJxLJQgU();
        }

        @Override // com.moneyfarm.sections.activities.models.Category
        /* renamed from: getDetailsTitle-JxLJQgU, reason: from getter */
        public String getDetailsTitle() {
            return this.detailsTitle;
        }
    };
    public static final Category AssetTransferOut = new Category("AssetTransferOut", 38) { // from class: com.moneyfarm.sections.activities.models.Category.AssetTransferOut
        private final String detailsTitle;

        {
            String m12844getActivityCategoryAssetTransferOutJxLJQgU = MfSSmithersKey.INSTANCE.m12844getActivityCategoryAssetTransferOutJxLJQgU();
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("telegram");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.detailsTitle = MfSSmithersKey.INSTANCE.m12845getActivityCategoryAssetTransferOutTitleJxLJQgU();
        }

        @Override // com.moneyfarm.sections.activities.models.Category
        /* renamed from: getDetailsTitle-JxLJQgU, reason: from getter */
        public String getDetailsTitle() {
            return this.detailsTitle;
        }
    };
    public static final Category CorporateAction = new Category("CorporateAction", 39) { // from class: com.moneyfarm.sections.activities.models.Category.CorporateAction
        private final String detailsTitle;

        {
            String m12850getActivityCategoryCorporateActionJxLJQgU = MfSSmithersKey.INSTANCE.m12850getActivityCategoryCorporateActionJxLJQgU();
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-03");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.detailsTitle = MfSSmithersKey.INSTANCE.m12851getActivityCategoryCorporateActionTitleJxLJQgU();
        }

        @Override // com.moneyfarm.sections.activities.models.Category
        /* renamed from: getDetailsTitle-JxLJQgU, reason: from getter */
        public String getDetailsTitle() {
            return this.detailsTitle;
        }
    };
    public static final Category TradingFees = new Category("TradingFees", 40, MfSSmithersKey.INSTANCE.m12899getActivityCategoryTradingFeesJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category WealthPlatformFee = new Category("WealthPlatformFee", 41, MfSSmithersKey.INSTANCE.m12901getActivityCategoryWealthPlatformFeeJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category Withdrawal = new Category("Withdrawal", 42, MfSSmithersKey.INSTANCE.m12902getActivityCategoryWithdrawalJxLJQgU(), HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01"));
    public static final Category WithholdingAccruedInterestTax = new Category("WithholdingAccruedInterestTax", 43, MfSSmithersKey.INSTANCE.m12895getActivityCategoryTaxWithholdingAccruedInterestJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category WithholdingCouponTax = new Category("WithholdingCouponTax", 44, MfSSmithersKey.INSTANCE.m12896getActivityCategoryTaxWithholdingCouponJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category WithholdingIssueDiscountTax = new Category("WithholdingIssueDiscountTax", 45, MfSSmithersKey.INSTANCE.m12897getActivityCategoryTaxWithholdingIssueDiscountJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));
    public static final Category ZASecurityTransferTax = new Category("ZASecurityTransferTax", 46, MfSSmithersKey.INSTANCE.m12890getActivityCategoryTaxSaSecurityTransferTaxJxLJQgU(), HugeIcons.INSTANCE.getIcon("invoice-01"));

    private static final /* synthetic */ Category[] $values() {
        return new Category[]{Default, AdvisoryFee, BeStockExchangeTax012, BeStockExchangeTax035, BeStockExchangeTax132, BondAccruedInterest, BondCoupon, BonusPayment, CurrencyConversionFee, CustodyFee, CapitalGainTax, CapitalGainTaxRefund, Deposit, Disinvestment, Dividend, DividendsTax, DividendsTaxRefund, Fee, FeeRefund, GBPTMLevy, GBStampDuty, GlobalCustodyFee, HKStampDuty, IEIrishPTML, IEStampDuty, ItFinancialTransactionTax, EsFinancialTransactionTax, FrFinancialTransactionTax, Investment, FinalMaturity, PartialMaturity, EarlyMaturity, MyStampDuty, StampDutyTax, StampDutyTaxRefund, UpFrontFee, Trade, AssetTransferIn, AssetTransferOut, CorporateAction, TradingFees, WealthPlatformFee, Withdrawal, WithholdingAccruedInterestTax, WithholdingCouponTax, WithholdingIssueDiscountTax, ZASecurityTransferTax};
    }

    public /* synthetic */ Category(String str, int i, String str2, IconInterface iconInterface, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, iconInterface);
    }

    public static EnumEntries<Category> getEntries() {
        return $ENTRIES;
    }

    public static Category valueOf(String str) {
        return (Category) Enum.valueOf(Category.class, str);
    }

    public static Category[] values() {
        return (Category[]) $VALUES.clone();
    }

    private Category(String str, int i, String str2, IconInterface iconInterface) {
        this.entryTitle = str2;
        this.icon = iconInterface;
        this.detailsTitle = str2;
    }

    /* renamed from: getEntryTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getEntryTitle() {
        return this.entryTitle;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    static {
        Category[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    /* renamed from: getDetailsTitle-JxLJQgU, reason: not valid java name and from getter */
    public String getDetailsTitle() {
        return this.detailsTitle;
    }
}
