package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CorporateActionEventType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionEventType;", "", "<init>", "(Ljava/lang/String;I)V", "Maturity", "PartialMaturity", "EarlyMaturity", "CallOnIntermediateSecurity", "Consent", "Disclosure", "DividendReinvestment", "RepurchaseOffer", "DividendOption", "Conversion", "Exchange", "ExtraOrdinaryGeneralMeeting", "WarrantExercise", "AnnualGeneralMeeting", "OrdinaryGeneralMeeting", "TenderOffer", "IntermediateSecurityDistribution", "StockSplit", "ReverseStockSplit", "Merger", "CapitalIncrease", "Delisting", "BonusIssue", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CorporateActionEventType[] $VALUES;

    @SerializedName("maturity")
    @SerialName("maturity")
    public static final CorporateActionEventType Maturity = new CorporateActionEventType("Maturity", 0);

    @SerializedName("partial-maturity")
    @SerialName("partial-maturity")
    public static final CorporateActionEventType PartialMaturity = new CorporateActionEventType("PartialMaturity", 1);

    @SerializedName("early-maturity")
    @SerialName("early-maturity")
    public static final CorporateActionEventType EarlyMaturity = new CorporateActionEventType("EarlyMaturity", 2);

    @SerializedName("call-on-intermediate-security")
    @SerialName("call-on-intermediate-security")
    public static final CorporateActionEventType CallOnIntermediateSecurity = new CorporateActionEventType("CallOnIntermediateSecurity", 3);

    @SerializedName("consent")
    @SerialName("consent")
    public static final CorporateActionEventType Consent = new CorporateActionEventType("Consent", 4);

    @SerializedName("disclosure")
    @SerialName("disclosure")
    public static final CorporateActionEventType Disclosure = new CorporateActionEventType("Disclosure", 5);

    @SerializedName("dividend-reinvestment")
    @SerialName("dividend-reinvestment")
    public static final CorporateActionEventType DividendReinvestment = new CorporateActionEventType("DividendReinvestment", 6);

    @SerializedName("repurchase-offer")
    @SerialName("repurchase-offer")
    public static final CorporateActionEventType RepurchaseOffer = new CorporateActionEventType("RepurchaseOffer", 7);

    @SerializedName("dividend-option")
    @SerialName("dividend-option")
    public static final CorporateActionEventType DividendOption = new CorporateActionEventType("DividendOption", 8);

    @SerializedName("conversion")
    @SerialName("conversion")
    public static final CorporateActionEventType Conversion = new CorporateActionEventType("Conversion", 9);

    @SerializedName("exchange")
    @SerialName("exchange")
    public static final CorporateActionEventType Exchange = new CorporateActionEventType("Exchange", 10);

    @SerializedName("extra-ordinary-general-meeting")
    @SerialName("extra-ordinary-general-meeting")
    public static final CorporateActionEventType ExtraOrdinaryGeneralMeeting = new CorporateActionEventType("ExtraOrdinaryGeneralMeeting", 11);

    @SerializedName("warrant-exercise")
    @SerialName("warrant-exercise")
    public static final CorporateActionEventType WarrantExercise = new CorporateActionEventType("WarrantExercise", 12);

    @SerializedName("annual-general-meeting")
    @SerialName("annual-general-meeting")
    public static final CorporateActionEventType AnnualGeneralMeeting = new CorporateActionEventType("AnnualGeneralMeeting", 13);

    @SerializedName("ordinary-general-meeting")
    @SerialName("ordinary-general-meeting")
    public static final CorporateActionEventType OrdinaryGeneralMeeting = new CorporateActionEventType("OrdinaryGeneralMeeting", 14);

    @SerializedName("tender-offer")
    @SerialName("tender-offer")
    public static final CorporateActionEventType TenderOffer = new CorporateActionEventType("TenderOffer", 15);

    @SerializedName("intermediate-security-distribution")
    @SerialName("intermediate-security-distribution")
    public static final CorporateActionEventType IntermediateSecurityDistribution = new CorporateActionEventType("IntermediateSecurityDistribution", 16);

    @SerializedName("stock-split")
    @SerialName("stock-split")
    public static final CorporateActionEventType StockSplit = new CorporateActionEventType("StockSplit", 17);

    @SerializedName("reverse-stock-split")
    @SerialName("reverse-stock-split")
    public static final CorporateActionEventType ReverseStockSplit = new CorporateActionEventType("ReverseStockSplit", 18);

    @SerializedName("merger")
    @SerialName("merger")
    public static final CorporateActionEventType Merger = new CorporateActionEventType("Merger", 19);

    @SerializedName("capital-increase")
    @SerialName("capital-increase")
    public static final CorporateActionEventType CapitalIncrease = new CorporateActionEventType("CapitalIncrease", 20);

    @SerializedName("delisting")
    @SerialName("delisting")
    public static final CorporateActionEventType Delisting = new CorporateActionEventType("Delisting", 21);

    @SerializedName("bonus-issue")
    @SerialName("bonus-issue")
    public static final CorporateActionEventType BonusIssue = new CorporateActionEventType("BonusIssue", 22);

    private static final /* synthetic */ CorporateActionEventType[] $values() {
        return new CorporateActionEventType[]{Maturity, PartialMaturity, EarlyMaturity, CallOnIntermediateSecurity, Consent, Disclosure, DividendReinvestment, RepurchaseOffer, DividendOption, Conversion, Exchange, ExtraOrdinaryGeneralMeeting, WarrantExercise, AnnualGeneralMeeting, OrdinaryGeneralMeeting, TenderOffer, IntermediateSecurityDistribution, StockSplit, ReverseStockSplit, Merger, CapitalIncrease, Delisting, BonusIssue};
    }

    public static EnumEntries<CorporateActionEventType> getEntries() {
        return $ENTRIES;
    }

    public static CorporateActionEventType valueOf(String str) {
        return (CorporateActionEventType) Enum.valueOf(CorporateActionEventType.class, str);
    }

    public static CorporateActionEventType[] values() {
        return (CorporateActionEventType[]) $VALUES.clone();
    }

    private CorporateActionEventType(String str, int i) {
    }

    static {
        CorporateActionEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
