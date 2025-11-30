package com.moneyfarm.sections.wizard;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.publicApi.InvestmentAllocationKt;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WizardResourceImage.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b>\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001IB9\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bH¨\u0006J"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "Lcom/moneyfarm/domain/KeyEnum;", "Ljava/io/Serializable;", "", "key", "", "resourceId", "", "animated", "", "loop", "icon", "Lcom/moneyfarm/sections/wizard/WizardResourceImage$Icon;", "<init>", "(Ljava/lang/String;ILjava/lang/String;IZZLcom/moneyfarm/sections/wizard/WizardResourceImage$Icon;)V", "getKey", "()Ljava/lang/String;", "getResourceId", "()I", "getAnimated", "()Z", "getLoop", "getIcon", "()Lcom/moneyfarm/sections/wizard/WizardResourceImage$Icon;", "IDCard", "DrivingLicense", "PassPort", "PIP", "SIPP", "ISA", "JISA", "GIA", "CASH", "CLASSIC", "ESG", "MANAGED", "FIXED", "PartialDisinvestment", "FullDisinvestment", "ItIdCardFront", "ItIdCardBack", "ItFiscalCodeFront", "ItFiscalCodeBack", "GenericDocumentFront", "GenericDocumentBack", "GenericPassportFront", "GenericPassportBack", "GenericIdentificationDocumentFront", "GenericIdentificationDocumentBack", "Magnifying", "FinancialCondition", "FinancialExperience", "RiskProfile", "PersonalDetails", "AntiMoneyLaundry", "OnfidoDocuments", "SustainabilityIllustration", "Abacus", "Flexible", "Medal", "Umbrella", "Confirmation", "Error", "Alert", "AddFundsIllustration", "AddPersonalDetailsIllustration", "CreateDraftPortfolioIllustration", "DiscoverInvestorProfileIllustration", "ReviewPortfolioIllustration", "TermsAndConditionsIllustration", "ThematicIntroIllustration", "ClockIllustration", "Undefined", "Icon", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardResourceImage implements KeyEnum, Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WizardResourceImage[] $VALUES;
    public static final WizardResourceImage Abacus;
    public static final WizardResourceImage AddFundsIllustration;
    public static final WizardResourceImage AddPersonalDetailsIllustration;
    public static final WizardResourceImage Alert;
    public static final WizardResourceImage AntiMoneyLaundry;
    public static final WizardResourceImage CASH;
    public static final WizardResourceImage CLASSIC;
    public static final WizardResourceImage ClockIllustration;
    public static final WizardResourceImage Confirmation;
    public static final WizardResourceImage CreateDraftPortfolioIllustration;
    public static final WizardResourceImage DiscoverInvestorProfileIllustration;
    public static final WizardResourceImage DrivingLicense;
    public static final WizardResourceImage ESG;
    public static final WizardResourceImage Error;
    public static final WizardResourceImage FIXED = new WizardResourceImage("FIXED", 12, InvestmentAllocationKt.FIXED_KEY, R.drawable.interest_illustration_fixed_small, 0 == true ? 1 : 0, false, null, 28, null);
    public static final WizardResourceImage FinancialCondition;
    public static final WizardResourceImage FinancialExperience;
    public static final WizardResourceImage Flexible;
    public static final WizardResourceImage FullDisinvestment;
    public static final WizardResourceImage GIA;
    public static final WizardResourceImage GenericDocumentBack;
    public static final WizardResourceImage GenericDocumentFront;
    public static final WizardResourceImage GenericIdentificationDocumentBack;
    public static final WizardResourceImage GenericIdentificationDocumentFront;
    public static final WizardResourceImage GenericPassportBack;
    public static final WizardResourceImage GenericPassportFront;
    public static final WizardResourceImage IDCard;
    public static final WizardResourceImage ISA;
    public static final WizardResourceImage ItFiscalCodeBack;
    public static final WizardResourceImage ItFiscalCodeFront;
    public static final WizardResourceImage ItIdCardBack;
    public static final WizardResourceImage ItIdCardFront;
    public static final WizardResourceImage JISA;
    public static final WizardResourceImage MANAGED = new WizardResourceImage("MANAGED", 11, InvestmentAllocationKt.MANAGED_KEY, R.drawable.interest_illustration_managed_small, false, false, null, 28, null);
    public static final WizardResourceImage Magnifying;
    public static final WizardResourceImage Medal;
    public static final WizardResourceImage OnfidoDocuments;
    public static final WizardResourceImage PIP;
    public static final WizardResourceImage PartialDisinvestment;
    public static final WizardResourceImage PassPort;
    public static final WizardResourceImage PersonalDetails;
    public static final WizardResourceImage ReviewPortfolioIllustration;
    public static final WizardResourceImage RiskProfile;
    public static final WizardResourceImage SIPP;
    public static final WizardResourceImage SustainabilityIllustration;
    public static final WizardResourceImage TermsAndConditionsIllustration;
    public static final WizardResourceImage ThematicIntroIllustration;
    public static final WizardResourceImage Umbrella;
    public static final WizardResourceImage Undefined;
    private final boolean animated;
    private final Icon icon;
    private final String key;
    private final boolean loop;
    private final int resourceId;

    private static final /* synthetic */ WizardResourceImage[] $values() {
        return new WizardResourceImage[]{IDCard, DrivingLicense, PassPort, PIP, SIPP, ISA, JISA, GIA, CASH, CLASSIC, ESG, MANAGED, FIXED, PartialDisinvestment, FullDisinvestment, ItIdCardFront, ItIdCardBack, ItFiscalCodeFront, ItFiscalCodeBack, GenericDocumentFront, GenericDocumentBack, GenericPassportFront, GenericPassportBack, GenericIdentificationDocumentFront, GenericIdentificationDocumentBack, Magnifying, FinancialCondition, FinancialExperience, RiskProfile, PersonalDetails, AntiMoneyLaundry, OnfidoDocuments, SustainabilityIllustration, Abacus, Flexible, Medal, Umbrella, Confirmation, Error, Alert, AddFundsIllustration, AddPersonalDetailsIllustration, CreateDraftPortfolioIllustration, DiscoverInvestorProfileIllustration, ReviewPortfolioIllustration, TermsAndConditionsIllustration, ThematicIntroIllustration, ClockIllustration, Undefined};
    }

    public static EnumEntries<WizardResourceImage> getEntries() {
        return $ENTRIES;
    }

    public static WizardResourceImage valueOf(String str) {
        return (WizardResourceImage) Enum.valueOf(WizardResourceImage.class, str);
    }

    public static WizardResourceImage[] values() {
        return (WizardResourceImage[]) $VALUES.clone();
    }

    private WizardResourceImage(String str, int i, String str2, int i2, boolean z, boolean z2, Icon icon) {
        this.key = str2;
        this.resourceId = i2;
        this.animated = z;
        this.loop = z2;
        this.icon = icon;
    }

    /* synthetic */ WizardResourceImage(String str, int i, String str2, int i2, boolean z, boolean z2, Icon icon, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, i2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? null : icon);
    }

    public final boolean getAnimated() {
        return this.animated;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final int getResourceId() {
        return this.resourceId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z = false;
        IDCard = new WizardResourceImage("IDCard", 0, "it_idCard", R.drawable.doc_it_id_card_icon, false, z, null, 28, null);
        boolean z2 = false;
        DrivingLicense = new WizardResourceImage("DrivingLicense", 1, "it_drivingLicense", R.drawable.doc_generic_id_document_icon, z, z2, null, 28, null);
        boolean z3 = false;
        PassPort = new WizardResourceImage("PassPort", 2, "it_passport", R.drawable.doc_generic_passport_icon, z2, z3, null, 28, null);
        boolean z4 = false;
        PIP = new WizardResourceImage("PIP", 3, "PIP", R.drawable.product_illustration_pension_small, z3, z4, null, 28, null);
        boolean z5 = false;
        SIPP = new WizardResourceImage("SIPP", 4, "SIPP", R.drawable.product_illustration_pension_small, z4, z5, null, 28, null);
        boolean z6 = false;
        ISA = new WizardResourceImage("ISA", 5, "ISA", R.drawable.product_illustration_isa_small, z5, z6, null, 28, null);
        boolean z7 = false;
        JISA = new WizardResourceImage("JISA", 6, "JISA", R.drawable.product_illustration_jisa_small, z6, z7, null, 28, null);
        boolean z8 = false;
        GIA = new WizardResourceImage("GIA", 7, "GIA", R.drawable.product_illustration_gia_small, z7, z8, null, 28, null);
        boolean z9 = false;
        CASH = new WizardResourceImage("CASH", 8, InvestmentStyleKt.CASH_KEY, R.drawable.interest_illustration_liquidity_plus_small, z8, z9, null, 28, null);
        boolean z10 = false;
        CLASSIC = new WizardResourceImage("CLASSIC", 9, InvestmentStyleKt.CLASSIC_KEY, R.drawable.interest_illustration_classic_small, z9, z10, null, 28, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        ESG = new WizardResourceImage("ESG", 10, InvestmentStyleKt.ESG_KEY, R.drawable.interest_illustration_esg_small, z10, false, null, 28, defaultConstructorMarker);
        Object[] objArr = 0 == true ? 1 : 0;
        PartialDisinvestment = new WizardResourceImage("PartialDisinvestment", 13, "partial-disinvestment", 0 == true ? 1 : 0, false, false, new Icon(HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01"), 0, objArr, 6, 0 == true ? 1 : 0), 12, null);
        boolean z11 = false;
        FullDisinvestment = new WizardResourceImage("FullDisinvestment", 14, "full-disinvestment", 0 == true ? 1 : 0, false, z11, new Icon(HugeIcons.INSTANCE.getIcon("coins-01"), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 6, null), 12, null);
        boolean z12 = false;
        ItIdCardFront = new WizardResourceImage("ItIdCardFront", 15, "it_idCard_front", R.drawable.doc_it_id_card_front, z11, z12, null, 28, null);
        boolean z13 = false;
        ItIdCardBack = new WizardResourceImage("ItIdCardBack", 16, "it_idCard_back", R.drawable.doc_it_id_card_back, z12, z13, null, 28, null);
        boolean z14 = false;
        ItFiscalCodeFront = new WizardResourceImage("ItFiscalCodeFront", 17, "it_fiscalCode_front", R.drawable.doc_it_fiscal_code_front, z13, z14, null, 28, null);
        boolean z15 = false;
        ItFiscalCodeBack = new WizardResourceImage("ItFiscalCodeBack", 18, "it_fiscalCode_back", R.drawable.doc_it_fiscal_code_back, z14, z15, null, 28, null);
        boolean z16 = false;
        GenericDocumentFront = new WizardResourceImage("GenericDocumentFront", 19, "generic_document_front", R.drawable.doc_generic_document, z15, z16, null, 28, 0 == true ? 1 : 0);
        boolean z17 = false;
        GenericDocumentBack = new WizardResourceImage("GenericDocumentBack", 20, "generic_document_back", R.drawable.doc_generic_document, z16, z17, null, 28, null);
        GenericPassportFront = new WizardResourceImage("GenericPassportFront", 21, "generic_passport_front", R.drawable.doc_generic_passport_front, z17, false, null, 28, defaultConstructorMarker);
        boolean z18 = false;
        GenericPassportBack = new WizardResourceImage("GenericPassportBack", 22, "generic_passport_back", R.drawable.doc_generic_passport_back, false, z18, null, 28, null);
        boolean z19 = false;
        GenericIdentificationDocumentFront = new WizardResourceImage("GenericIdentificationDocumentFront", 23, "generic_identificationDocument_front", R.drawable.doc_generic_id_document_front, z18, z19, null, 28, null);
        boolean z20 = false;
        GenericIdentificationDocumentBack = new WizardResourceImage("GenericIdentificationDocumentBack", 24, "generic_identificationDocument_back", R.drawable.doc_generic_id_document_back, z19, z20, null, 28, null);
        boolean z21 = false;
        Magnifying = new WizardResourceImage("Magnifying", 25, "magnifying-glass", R.drawable.mf_magnifying_glass, z20, z21, null, 28, null);
        boolean z22 = false;
        FinancialCondition = new WizardResourceImage("FinancialCondition", 26, "financialCondition", R.drawable.illustration_financial_situation, z21, z22, null, 28, null);
        boolean z23 = false;
        FinancialExperience = new WizardResourceImage("FinancialExperience", 27, "financialExperience", R.drawable.illustration_investing_experience, z22, z23, null, 28, null);
        boolean z24 = false;
        RiskProfile = new WizardResourceImage("RiskProfile", 28, "riskProfile", R.drawable.illustration_risk_attitude, z23, z24, null, 28, null);
        boolean z25 = false;
        PersonalDetails = new WizardResourceImage("PersonalDetails", 29, "personalDetails", R.drawable.illustration_personal_details, z24, z25, null, 28, null);
        boolean z26 = false;
        AntiMoneyLaundry = new WizardResourceImage("AntiMoneyLaundry", 30, "aml", R.drawable.illustration_aml, z25, z26, null, 28, 0 == true ? 1 : 0);
        boolean z27 = false;
        OnfidoDocuments = new WizardResourceImage("OnfidoDocuments", 31, "onfidoDocuments", R.drawable.illustration_kyc, z26, z27, null, 28, null);
        SustainabilityIllustration = new WizardResourceImage("SustainabilityIllustration", 32, "sustainability-illustration", R.drawable.illustration_sustainability_preferences, z27, false, null, 28, defaultConstructorMarker);
        boolean z28 = false;
        Abacus = new WizardResourceImage("Abacus", 33, "abacus", R.drawable.mf_abacus, false, z28, null, 28, null);
        boolean z29 = false;
        Flexible = new WizardResourceImage("Flexible", 34, "flexible", R.drawable.mf_flexible, z28, z29, null, 28, null);
        boolean z30 = false;
        Medal = new WizardResourceImage("Medal", 35, "medal", R.drawable.mf_medal, z29, z30, null, 28, null);
        Umbrella = new WizardResourceImage("Umbrella", 36, "umbrella", R.drawable.mf_umbrella, z30, false, null, 28, null);
        Confirmation = new WizardResourceImage("Confirmation", 37, "confirmation", com.moneyfarm.designSystem.R.raw.ic_animated_confirmation, true, false, null, 16, null);
        Error = new WizardResourceImage("Error", 38, "error", com.moneyfarm.designSystem.R.raw.ic_animated_error, true, false, null, 16, null);
        boolean z31 = false;
        Alert = new WizardResourceImage("Alert", 39, "alert", R.raw.ic_animated_alert, true, z31, null, 16, null);
        boolean z32 = false;
        AddFundsIllustration = new WizardResourceImage("AddFundsIllustration", 40, "add-funds-illustration", R.drawable.illustration_add_funds, z31, z32, null, 28, null);
        boolean z33 = false;
        AddPersonalDetailsIllustration = new WizardResourceImage("AddPersonalDetailsIllustration", 41, "add-personal-details-illustration", R.drawable.illustration_add_personal_details, z32, z33, null, 28, 0 == true ? 1 : 0);
        boolean z34 = false;
        CreateDraftPortfolioIllustration = new WizardResourceImage("CreateDraftPortfolioIllustration", 42, "create-draft-portfolio-illustration", R.drawable.illustration_create_portfolio, z33, z34, null, 28, null);
        DiscoverInvestorProfileIllustration = new WizardResourceImage("DiscoverInvestorProfileIllustration", 43, "discover-investor-profile-illustration", R.drawable.illustration_investor_profile, z34, false, null, 28, defaultConstructorMarker);
        boolean z35 = false;
        ReviewPortfolioIllustration = new WizardResourceImage("ReviewPortfolioIllustration", 44, "review-portfolio-illustration", R.drawable.illustration_review_portfolio, false, z35, null, 28, null);
        boolean z36 = false;
        TermsAndConditionsIllustration = new WizardResourceImage("TermsAndConditionsIllustration", 45, "terms-and-conditions-illustration", R.drawable.mf_terms_and_conditions_illustration, z35, z36, null, 28, null);
        ThematicIntroIllustration = new WizardResourceImage("ThematicIntroIllustration", 46, "thematic-intro-illustration", R.drawable.illustration_thematics_plant_large, z36, false, null, 28, null);
        boolean z37 = false;
        ClockIllustration = new WizardResourceImage("ClockIllustration", 47, "clock-illustration", R.drawable.mf_clock_illustration, 0 == true ? 1 : 0, z37, null, 28, null);
        Undefined = new WizardResourceImage("Undefined", 48, "undefined", 0 == true ? 1 : 0, z37, false, null, 28, null);
        WizardResourceImage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    /* compiled from: WizardResourceImage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardResourceImage$Icon;", "", "iconInterface", "Lcom/moneyfarm/ds/IconInterface;", "iconColorRes", "", "bgColorRes", "<init>", "(Lcom/moneyfarm/ds/IconInterface;II)V", "getIconInterface", "()Lcom/moneyfarm/ds/IconInterface;", "getIconColorRes", "()I", "getBgColorRes", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Icon {
        public static final int $stable = 8;
        private final int bgColorRes;
        private final int iconColorRes;
        private final IconInterface iconInterface;

        public static /* synthetic */ Icon copy$default(Icon icon, IconInterface iconInterface, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                iconInterface = icon.iconInterface;
            }
            if ((i3 & 2) != 0) {
                i = icon.iconColorRes;
            }
            if ((i3 & 4) != 0) {
                i2 = icon.bgColorRes;
            }
            return icon.copy(iconInterface, i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIconInterface() {
            return this.iconInterface;
        }

        /* renamed from: component2, reason: from getter */
        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        /* renamed from: component3, reason: from getter */
        public final int getBgColorRes() {
            return this.bgColorRes;
        }

        public final Icon copy(IconInterface iconInterface, int iconColorRes, int bgColorRes) {
            Intrinsics.checkNotNullParameter(iconInterface, "iconInterface");
            return new Icon(iconInterface, iconColorRes, bgColorRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.areEqual(this.iconInterface, icon.iconInterface) && this.iconColorRes == icon.iconColorRes && this.bgColorRes == icon.bgColorRes;
        }

        public int hashCode() {
            return (((this.iconInterface.hashCode() * 31) + Integer.hashCode(this.iconColorRes)) * 31) + Integer.hashCode(this.bgColorRes);
        }

        public String toString() {
            return "Icon(iconInterface=" + this.iconInterface + ", iconColorRes=" + this.iconColorRes + ", bgColorRes=" + this.bgColorRes + ")";
        }

        public Icon(IconInterface iconInterface, int i, int i2) {
            Intrinsics.checkNotNullParameter(iconInterface, "iconInterface");
            this.iconInterface = iconInterface;
            this.iconColorRes = i;
            this.bgColorRes = i2;
        }

        public /* synthetic */ Icon(IconInterface iconInterface, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(iconInterface, (i3 & 2) != 0 ? com.moneyfarm.designSystem.R.color.InterfaceFeedbackTipStrong : i, (i3 & 4) != 0 ? com.moneyfarm.designSystem.R.color.InterfaceFeedbackTipLightest : i2);
        }

        public final int getBgColorRes() {
            return this.bgColorRes;
        }

        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        public final IconInterface getIconInterface() {
            return this.iconInterface;
        }
    }
}
