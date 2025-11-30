package com.moneyfarm.core.facilities.featureproviding;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.domain.entities.PlatformEntity;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Feature.kt */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\bJ\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:D\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPB'\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001YQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "Lcom/moneyfarm/domain/KeyEnum;", "key", "", "arguments", "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getKey", "()Ljava/lang/String;", "getArguments", "()Ljava/util/Map;", "AppInbox", "ActionPanelMfa", "BankAccountStatementUpload", "BookACall", "BookGroupSession", "CreateCashInvestmentStylePortfolio", "DashboardImmediateCallback", "DashboardISABanner", "DashboardMinInvestmentNotification", "DashboardPerformanceAlert", "DashboardPortfolioChart", "DashboardVerifyBankAccountNudge", "DedicatedConsultant", "DedicatedConsultantCalendar", "DeviceEnrolment2fa", "DisinvestmentFlow", "EsgDashboardFeature", "GuidedJourneyPostSignup", "JisaEnabled", "LiquidityPlusBanner", "MFALoginEnrollment", "MFASignupSmsEnrollment", "MFASignupSmsEnrollmentMandatory", "MobileAccessibilityTracking", "MobileChat", "OnboardingJourneyLanding", "PortfolioDetailsPerformanceDefaultRange", "PortfolioPreviewFees", "PortfolioPreviewStories", "Pricing2025ActivePackage", "PromptReview", "ReviewCashInvestmentStylePortfolio", "ServiceAvailabilityCheck", "TradeAmountFxCurrency", "ThematicContactUs", "ThematicCreatePortfolioMpo", "ThematicInvesting", "ThematicSortedThemes", "ValueBreakdown", "XOProducts", "LifeInsuranceEnabled", "LifeInsurancePortfolioHistory", "LifeInsuranceAddFunds", "LifeInsuranceLineA", "TwVsMw", "PastAndFutureReturns", "BenchmarkComparison", "IssuerPromoFreeFees", "CuratedCollections", "CollectionProduct", "CollectionsExploreProduct", "BlockTrading", "XoFreeTradesPromo", "SellingPointsEmptyPortfolio", "RecurringPlan", "SippV2", "SippV2MigrationMessage", "RegularInvestementsPayment", "W8BenForm", "PortfolioDetailsAiReport", "XoPacForecast", "DashboardDeeplink", "XoEtnAppropriateness", "XoAdvancedFilters", "InviteAFriendBadgeMode", "XoPacNewUsersCta", "InviteAFriendInvoicePage", "InviteFriendPortfolioPerformanceBreakdown", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ActionPanelMfa;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$AppInbox;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BankAccountStatementUpload;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BenchmarkComparison;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BlockTrading;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookGroupSession;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionProduct;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionsExploreProduct;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CreateCashInvestmentStylePortfolio;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardDeeplink;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardISABanner;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardImmediateCallback;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardMinInvestmentNotification;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardPerformanceAlert;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardPortfolioChart;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardVerifyBankAccountNudge;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DedicatedConsultant;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DedicatedConsultantCalendar;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DeviceEnrolment2fa;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DisinvestmentFlow;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$EsgDashboardFeature;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$GuidedJourneyPostSignup;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendInvoicePage;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteFriendPortfolioPerformanceBreakdown;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$IssuerPromoFreeFees;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$JisaEnabled;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsuranceAddFunds;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsuranceEnabled;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsuranceLineA;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsurancePortfolioHistory;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$LiquidityPlusBanner;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$MFALoginEnrollment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$MFASignupSmsEnrollment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$MFASignupSmsEnrollmentMandatory;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$MobileAccessibilityTracking;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$MobileChat;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$PastAndFutureReturns;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioDetailsAiReport;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioDetailsPerformanceDefaultRange;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioPreviewFees;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioPreviewStories;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$Pricing2025ActivePackage;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$PromptReview;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$RecurringPlan;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$RegularInvestementsPayment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ReviewCashInvestmentStylePortfolio;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$SellingPointsEmptyPortfolio;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ServiceAvailabilityCheck;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$SippV2;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$SippV2MigrationMessage;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicContactUs;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicCreatePortfolioMpo;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicInvesting;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicSortedThemes;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$TradeAmountFxCurrency;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$TwVsMw;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ValueBreakdown;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$W8BenForm;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XOProducts;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoAdvancedFilters;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoEtnAppropriateness;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoFreeTradesPromo;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacForecast;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class Feature implements KeyEnum {
    public static final int $stable = 8;
    private final Map<String, Object> arguments;
    private final String key;

    public /* synthetic */ Feature(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map);
    }

    private Feature(String str, Map<String, ? extends Object> map) {
        this.key = str;
        this.arguments = map;
    }

    public /* synthetic */ Feature(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? MapsKt.emptyMap() : map, null);
    }

    public final Map<String, Object> getArguments() {
        return this.arguments;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$AppInbox;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class AppInbox extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public AppInbox() {
            super("enable_app_inbox", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ActionPanelMfa;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ActionPanelMfa extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ActionPanelMfa() {
            super("actionpanel_mfa", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BankAccountStatementUpload;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BankAccountStatementUpload extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public BankAccountStatementUpload() {
            super("bank_account_statement_upload", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0003\n\u000b\fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "context", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "activeCustomer", "", "reason", "", "<init>", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;ZLjava/lang/String;)V", "Context", "Result", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BookACall extends Feature {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public BookACall(Context context, boolean z, String str) {
            super("book_a_call", MapsKt.build(r1), null);
            Intrinsics.checkNotNullParameter(context, "context");
            Map createMapBuilder = MapsKt.createMapBuilder();
            createMapBuilder.put("context", context.getKey());
            createMapBuilder.put("active_customer", Boolean.valueOf(z));
            if (str != null) {
                createMapBuilder.put("reason", str);
            }
            Unit unit = Unit.INSTANCE;
        }

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u000e\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", TypedValues.Custom.NAME, "Generic", "AdviceCentre", "ApplicationCreation", "ApplyPromo", "Dashboard", "Disinvestment", "Explore", "LifeInsurance", "Pension", "ProductDetails", "ProductList", "UpgradeWealthTier", "WizardPfPreview", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$AdviceCentre;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ApplicationCreation;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ApplyPromo;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Custom;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Dashboard;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Disinvestment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Explore;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Generic;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$LifeInsurance;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Pension;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ProductDetails;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ProductList;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$UpgradeWealthTier;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$WizardPfPreview;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static abstract class Context {
            public static final int $stable = 0;
            private final String key;

            public /* synthetic */ Context(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Custom;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "key", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Custom extends Context {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Custom(String key) {
                    super(key, null);
                    Intrinsics.checkNotNullParameter(key, "key");
                }
            }

            private Context(String str) {
                this.key = str;
            }

            public final String getKey() {
                return this.key;
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Generic;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Generic extends Context {
                public static final int $stable = 0;
                public static final Generic INSTANCE = new Generic();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Generic)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -628001691;
                }

                public String toString() {
                    return "Generic";
                }

                private Generic() {
                    super(BookACallContext.KEY_GENERIC, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$AdviceCentre;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class AdviceCentre extends Context {
                public static final int $stable = 0;
                public static final AdviceCentre INSTANCE = new AdviceCentre();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof AdviceCentre)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -868443355;
                }

                public String toString() {
                    return "AdviceCentre";
                }

                private AdviceCentre() {
                    super(BookACallContext.KEY_ADVICE_CENTRE, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ApplicationCreation;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class ApplicationCreation extends Context {
                public static final int $stable = 0;
                public static final ApplicationCreation INSTANCE = new ApplicationCreation();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ApplicationCreation)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -1119580707;
                }

                public String toString() {
                    return "ApplicationCreation";
                }

                private ApplicationCreation() {
                    super(BookACallContext.KEY_APPLICATION_CREATION, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ApplyPromo;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class ApplyPromo extends Context {
                public static final int $stable = 0;
                public static final ApplyPromo INSTANCE = new ApplyPromo();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ApplyPromo)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -157799181;
                }

                public String toString() {
                    return "ApplyPromo";
                }

                private ApplyPromo() {
                    super(BookACallContext.KEY_APPLY_PROMO, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Dashboard;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Dashboard extends Context {
                public static final int $stable = 0;
                public static final Dashboard INSTANCE = new Dashboard();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Dashboard)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 745728418;
                }

                public String toString() {
                    return "Dashboard";
                }

                private Dashboard() {
                    super(BookACallContext.KEY_DASHBOARD, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Disinvestment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Disinvestment extends Context {
                public static final int $stable = 0;
                public static final Disinvestment INSTANCE = new Disinvestment();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Disinvestment)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1381475823;
                }

                public String toString() {
                    return "Disinvestment";
                }

                private Disinvestment() {
                    super("disinvestment", null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Explore;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Explore extends Context {
                public static final int $stable = 0;
                public static final Explore INSTANCE = new Explore();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Explore)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -1857002207;
                }

                public String toString() {
                    return "Explore";
                }

                private Explore() {
                    super(BookACallContext.KEY_EXPLORE, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$LifeInsurance;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class LifeInsurance extends Context {
                public static final int $stable = 0;
                public static final LifeInsurance INSTANCE = new LifeInsurance();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LifeInsurance)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -1600193716;
                }

                public String toString() {
                    return "LifeInsurance";
                }

                private LifeInsurance() {
                    super("life-insurance", null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$Pension;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Pension extends Context {
                public static final int $stable = 0;
                public static final Pension INSTANCE = new Pension();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Pension)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -1229994532;
                }

                public String toString() {
                    return "Pension";
                }

                private Pension() {
                    super(BookACallContext.KEY_PENSION, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ProductDetails;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class ProductDetails extends Context {
                public static final int $stable = 0;
                public static final ProductDetails INSTANCE = new ProductDetails();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ProductDetails)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -570270715;
                }

                public String toString() {
                    return "ProductDetails";
                }

                private ProductDetails() {
                    super(BookACallContext.KEY_PRODUCT_DETAILS, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$ProductList;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class ProductList extends Context {
                public static final int $stable = 0;
                public static final ProductList INSTANCE = new ProductList();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ProductList)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -134720069;
                }

                public String toString() {
                    return "ProductList";
                }

                private ProductList() {
                    super(BookACallContext.KEY_PRODUCT_LIST, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$UpgradeWealthTier;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class UpgradeWealthTier extends Context {
                public static final int $stable = 0;
                public static final UpgradeWealthTier INSTANCE = new UpgradeWealthTier();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof UpgradeWealthTier)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1077309305;
                }

                public String toString() {
                    return "UpgradeWealthTier";
                }

                private UpgradeWealthTier() {
                    super(BookACallContext.KEY_UPGRADE_WEALTH_TIER, null);
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context$WizardPfPreview;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class WizardPfPreview extends Context {
                public static final int $stable = 0;
                public static final WizardPfPreview INSTANCE = new WizardPfPreview();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof WizardPfPreview)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1558096981;
                }

                public String toString() {
                    return "WizardPfPreview";
                }

                private WizardPfPreview() {
                    super(BookACallContext.KEY_WIZARD_PF_PREVIEW, null);
                }
            }
        }

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result;", "", "Off", "On", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result$Off;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result$On;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public interface Result {

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result$Off;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Off implements Result {
                public static final int $stable = 0;
                public static final Off INSTANCE = new Off();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Off)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1610507249;
                }

                public String toString() {
                    return "Off";
                }

                private Off() {
                }
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result$On;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result;", "category", "", "<init>", "(Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class On implements Result {
                public static final int $stable = 0;
                private final String category;

                public static /* synthetic */ On copy$default(On on, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = on.category;
                    }
                    return on.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getCategory() {
                    return this.category;
                }

                public final On copy(String category) {
                    Intrinsics.checkNotNullParameter(category, "category");
                    return new On(category);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof On) && Intrinsics.areEqual(this.category, ((On) other).category);
                }

                public int hashCode() {
                    return this.category.hashCode();
                }

                public String toString() {
                    return "On(category=" + this.category + ")";
                }

                public On(String category) {
                    Intrinsics.checkNotNullParameter(category, "category");
                    this.category = category;
                }

                public final String getCategory() {
                    return this.category;
                }
            }
        }

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Companion;", "", "<init>", "()V", "getResult", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Result;", "value", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Result getResult(String value) {
                if (value == null || Intrinsics.areEqual(value, "off")) {
                    return Result.Off.INSTANCE;
                }
                return new Result.On(value);
            }
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookGroupSession;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BookGroupSession extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public BookGroupSession() {
            super("book_group_session", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CreateCashInvestmentStylePortfolio;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CreateCashInvestmentStylePortfolio extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public CreateCashInvestmentStylePortfolio() {
            super("create_cash_investment_style_portfolio", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardImmediateCallback;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardImmediateCallback extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardImmediateCallback() {
            super("dashboard_immediate_callback", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardISABanner;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardISABanner extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardISABanner() {
            super("dashboard_isa_banner", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardMinInvestmentNotification;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardMinInvestmentNotification extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardMinInvestmentNotification() {
            super("gb_min_investment_feb_2020", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardPerformanceAlert;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardPerformanceAlert extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardPerformanceAlert() {
            super("dashboard_performance_alert", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardPortfolioChart;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardPortfolioChart extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardPortfolioChart() {
            super("dashboard_portfolio_chart", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardVerifyBankAccountNudge;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardVerifyBankAccountNudge extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardVerifyBankAccountNudge() {
            super("dashboard_verify_bank_account_nudge", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DedicatedConsultant;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DedicatedConsultant extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DedicatedConsultant() {
            super("dedicated_consultant", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DedicatedConsultantCalendar;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "isWizard", "", "<init>", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DedicatedConsultantCalendar extends Feature {
        public static final int $stable = 8;
        private final Boolean isWizard;

        /* JADX WARN: Multi-variable type inference failed */
        public DedicatedConsultantCalendar() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ DedicatedConsultantCalendar(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool);
        }

        /* renamed from: isWizard, reason: from getter */
        public final Boolean getIsWizard() {
            return this.isWizard;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public DedicatedConsultantCalendar(Boolean bool) {
            super("dedicated_consultant_calendar", MapsKt.build(r0), null);
            Map createMapBuilder = MapsKt.createMapBuilder();
            if (bool != null) {
                bool.booleanValue();
                createMapBuilder.put("isWizard", bool);
            }
            Unit unit = Unit.INSTANCE;
            this.isWizard = bool;
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DeviceEnrolment2fa;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DeviceEnrolment2fa extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DeviceEnrolment2fa() {
            super("device_enrolment_2fa", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DisinvestmentFlow;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "Value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DisinvestmentFlow extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DisinvestmentFlow$Value;", "", "<init>", "(Ljava/lang/String;I)V", "Client", "Wizard", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final class Value {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Value[] $VALUES;
            private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;

            @SerializedName("client")
            @SerialName("client")
            public static final Value Client = new Value("Client", 0);

            @SerializedName("wizard")
            @SerialName("wizard")
            public static final Value Wizard = new Value("Wizard", 1);

            private static final /* synthetic */ Value[] $values() {
                return new Value[]{Client, Wizard};
            }

            public static EnumEntries<Value> getEntries() {
                return $ENTRIES;
            }

            public static Value valueOf(String str) {
                return (Value) Enum.valueOf(Value.class, str);
            }

            public static Value[] values() {
                return (Value[]) $VALUES.clone();
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DisinvestmentFlow$Value$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$DisinvestmentFlow$Value;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private final /* synthetic */ KSerializer get$cachedSerializer() {
                    return (KSerializer) Value.$cachedSerializer$delegate.getValue();
                }

                public final KSerializer<Value> serializer() {
                    return get$cachedSerializer();
                }
            }

            private Value(String str, int i) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.core.facilities.featureproviding.Feature.DisinvestmentFlow.Value", values(), new String[]{"client", "wizard"}, new Annotation[][]{null, null}, null);
            }

            static {
                Value[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
                $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.Feature$DisinvestmentFlow$Value$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        KSerializer _init_$_anonymous_;
                        _init_$_anonymous_ = Feature.DisinvestmentFlow.Value._init_$_anonymous_();
                        return _init_$_anonymous_;
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DisinvestmentFlow() {
            super("disinvestment_flow", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$EsgDashboardFeature;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EsgDashboardFeature extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public EsgDashboardFeature() {
            super("esg_dashboard_feature", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$GuidedJourneyPostSignup;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class GuidedJourneyPostSignup extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public GuidedJourneyPostSignup() {
            super("guided_journey_post_signup", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$JisaEnabled;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class JisaEnabled extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public JisaEnabled() {
            super("jisa_release", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$LiquidityPlusBanner;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class LiquidityPlusBanner extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public LiquidityPlusBanner() {
            super("liquidity_plus_banner", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$MFALoginEnrollment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MFALoginEnrollment extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public MFALoginEnrollment() {
            super("mfa_login_enrollment", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$MFASignupSmsEnrollment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MFASignupSmsEnrollment extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public MFASignupSmsEnrollment() {
            super("mfa_signup_sms_enrollment", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$MFASignupSmsEnrollmentMandatory;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MFASignupSmsEnrollmentMandatory extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public MFASignupSmsEnrollmentMandatory() {
            super("mfa_signup_mandatory_sms_enrollment", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$MobileAccessibilityTracking;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MobileAccessibilityTracking extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public MobileAccessibilityTracking() {
            super("mobile_accessibility_tracking", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$MobileChat;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MobileChat extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public MobileChat() {
            super("mobile_chat", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "intent", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Intent;", "journey", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Journey;", "<init>", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Intent;Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Journey;)V", "getIntent", "()Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Intent;", "getJourney", "()Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Journey;", "Intent", "Journey", "Landing", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class OnboardingJourneyLanding extends Feature {
        public static final int $stable = 8;
        private final Intent intent;
        private final Journey journey;

        public final Intent getIntent() {
            return this.intent;
        }

        public final Journey getJourney() {
            return this.journey;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardingJourneyLanding(Intent intent, Journey journey) {
            super("onboarding_journey_landing", MapsKt.mutableMapOf(TuplesKt.to("journey", journey.getKey()), TuplesKt.to("intent", intent.getKey())), null);
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(journey, "journey");
            this.intent = intent;
            this.journey = journey;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Intent;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Focused", "Relaxed", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Intent {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Intent[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;
            public static final Intent Focused = new Intent("Focused", 0, "focused");
            public static final Intent Relaxed = new Intent("Relaxed", 1, "relaxed");
            private final String key;

            private static final /* synthetic */ Intent[] $values() {
                return new Intent[]{Focused, Relaxed};
            }

            public static EnumEntries<Intent> getEntries() {
                return $ENTRIES;
            }

            public static Intent valueOf(String str) {
                return (Intent) Enum.valueOf(Intent.class, str);
            }

            public static Intent[] values() {
                return (Intent[]) $VALUES.clone();
            }

            private Intent(String str, int i, String str2) {
                this.key = str2;
            }

            public final String getKey() {
                return this.key;
            }

            static {
                Intent[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Intent$Companion;", "", "<init>", "()V", "parse", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Intent;", "intent", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final Intent parse(String intent) {
                    Object obj;
                    Iterator<E> it = Intent.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.areEqual(((Intent) obj).getKey(), intent)) {
                            break;
                        }
                    }
                    Intent intent2 = (Intent) obj;
                    return intent2 == null ? Intent.Relaxed : intent2;
                }
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Journey;", "", "key", "", "platforms", "", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;)V", "getKey", "()Ljava/lang/String;", "Dis", "DisGia", "DisIsa", "DisIsaCash", "DisJisa", "DisPip", "DisSipp", "Esg", "Fct", "Liqui", "Theme", "Xo", "XoCt", "XoCtPac", "XoCtAdv", "XoGia", "XoIsa", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Journey {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Journey[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;
            private final String key;
            private final Set<PlatformEntity> platforms;
            public static final Journey Dis = new Journey("Dis", 0, "dis", SetsKt.setOf((Object[]) new PlatformEntity[]{PlatformEntity.GB, PlatformEntity.IT}));
            public static final Journey DisGia = new Journey("DisGia", 1, "dis-gia", SetsKt.setOf((Object[]) new PlatformEntity[]{PlatformEntity.GB, PlatformEntity.IT}));
            public static final Journey DisIsa = new Journey("DisIsa", 2, "dis-isa", SetsKt.setOf(PlatformEntity.GB));
            public static final Journey DisIsaCash = new Journey("DisIsaCash", 3, "dis-isa-cash", SetsKt.setOf(PlatformEntity.GB));
            public static final Journey DisJisa = new Journey("DisJisa", 4, "dis-jisa", SetsKt.setOf(PlatformEntity.GB));
            public static final Journey DisPip = new Journey("DisPip", 5, "dis-pip", SetsKt.setOf(PlatformEntity.IT));
            public static final Journey DisSipp = new Journey("DisSipp", 6, "dis-sipp", SetsKt.setOf(PlatformEntity.GB));
            public static final Journey Esg = new Journey("Esg", 7, InvestmentStyleKt.ESG_KEY, SetsKt.setOf((Object[]) new PlatformEntity[]{PlatformEntity.GB, PlatformEntity.IT}));
            public static final Journey Fct = new Journey("Fct", 8, "fct", SetsKt.setOf(PlatformEntity.GB));
            public static final Journey Liqui = new Journey("Liqui", 9, "liqui", SetsKt.setOf((Object[]) new PlatformEntity[]{PlatformEntity.GB, PlatformEntity.IT}));
            public static final Journey Theme = new Journey("Theme", 10, "theme", SetsKt.setOf((Object[]) new PlatformEntity[]{PlatformEntity.GB, PlatformEntity.IT}));
            public static final Journey Xo = new Journey("Xo", 11, "xo", SetsKt.setOf((Object[]) new PlatformEntity[]{PlatformEntity.GB, PlatformEntity.IT}));
            public static final Journey XoCt = new Journey("XoCt", 12, "xo-ct", SetsKt.setOf(PlatformEntity.IT));
            public static final Journey XoCtPac = new Journey("XoCtPac", 13, "xo-ct-pac", SetsKt.setOf(PlatformEntity.IT));
            public static final Journey XoCtAdv = new Journey("XoCtAdv", 14, "xo-ct-adv", SetsKt.setOf(PlatformEntity.IT));
            public static final Journey XoGia = new Journey("XoGia", 15, "xo-gia", SetsKt.setOf(PlatformEntity.GB));
            public static final Journey XoIsa = new Journey("XoIsa", 16, "xo-isa", SetsKt.setOf(PlatformEntity.GB));

            private static final /* synthetic */ Journey[] $values() {
                return new Journey[]{Dis, DisGia, DisIsa, DisIsaCash, DisJisa, DisPip, DisSipp, Esg, Fct, Liqui, Theme, Xo, XoCt, XoCtPac, XoCtAdv, XoGia, XoIsa};
            }

            public static EnumEntries<Journey> getEntries() {
                return $ENTRIES;
            }

            public static Journey valueOf(String str) {
                return (Journey) Enum.valueOf(Journey.class, str);
            }

            public static Journey[] values() {
                return (Journey[]) $VALUES.clone();
            }

            private Journey(String str, int i, String str2, Set set) {
                this.key = str2;
                this.platforms = set;
            }

            public final String getKey() {
                return this.key;
            }

            static {
                Journey[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Journey$Companion;", "", "<init>", "()V", "parse", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Journey;", "journey", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final Journey parse(String journey, PlatformEntity platform) {
                    Object obj;
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Iterator<E> it = Journey.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        Journey journey2 = (Journey) obj;
                        if (Intrinsics.areEqual(journey, journey2.getKey()) && journey2.platforms.contains(platform)) {
                            break;
                        }
                    }
                    return (Journey) obj;
                }
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Landing;", "", "<init>", "(Ljava/lang/String;I)V", "JourneyExplore", "ProductDetails", "ApplicationStart", "Explore", "Discover", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final class Landing {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Landing[] $VALUES;
            private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;

            @SerializedName("journey_explore")
            @SerialName("journey_explore")
            public static final Landing JourneyExplore = new Landing("JourneyExplore", 0);

            @SerializedName("product_details")
            @SerialName("product_details")
            public static final Landing ProductDetails = new Landing("ProductDetails", 1);

            @SerializedName("application_start")
            @SerialName("application_start")
            public static final Landing ApplicationStart = new Landing("ApplicationStart", 2);

            @SerializedName(BookACallContext.KEY_EXPLORE)
            @SerialName(BookACallContext.KEY_EXPLORE)
            public static final Landing Explore = new Landing("Explore", 3);

            @SerializedName("discover")
            @SerialName("discover")
            public static final Landing Discover = new Landing("Discover", 4);

            private static final /* synthetic */ Landing[] $values() {
                return new Landing[]{JourneyExplore, ProductDetails, ApplicationStart, Explore, Discover};
            }

            public static EnumEntries<Landing> getEntries() {
                return $ENTRIES;
            }

            public static Landing valueOf(String str) {
                return (Landing) Enum.valueOf(Landing.class, str);
            }

            public static Landing[] values() {
                return (Landing[]) $VALUES.clone();
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Landing$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$OnboardingJourneyLanding$Landing;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private final /* synthetic */ KSerializer get$cachedSerializer() {
                    return (KSerializer) Landing.$cachedSerializer$delegate.getValue();
                }

                public final KSerializer<Landing> serializer() {
                    return get$cachedSerializer();
                }
            }

            private Landing(String str, int i) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.core.facilities.featureproviding.Feature.OnboardingJourneyLanding.Landing", values(), new String[]{"journey_explore", "product_details", "application_start", BookACallContext.KEY_EXPLORE, "discover"}, new Annotation[][]{null, null, null, null, null}, null);
            }

            static {
                Landing[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
                $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.Feature$OnboardingJourneyLanding$Landing$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        KSerializer _init_$_anonymous_;
                        _init_$_anonymous_ = Feature.OnboardingJourneyLanding.Landing._init_$_anonymous_();
                        return _init_$_anonymous_;
                    }
                });
            }
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioDetailsPerformanceDefaultRange;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioDetailsPerformanceDefaultRange extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioDetailsPerformanceDefaultRange() {
            super("portfolio_details_performance_default_range", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioPreviewFees;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioPreviewFees extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioPreviewFees() {
            super("portfolio_preview_fees", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioPreviewStories;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioPreviewStories extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioPreviewStories() {
            super("portfolio_preview_stories", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$Pricing2025ActivePackage;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Pricing2025ActivePackage extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public Pricing2025ActivePackage() {
            super("pricing_2025_active_package", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$PromptReview;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "daysFromLastReview", "", "<init>", "(I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PromptReview extends Feature {
        public static final int $stable = 8;

        public PromptReview(int i) {
            super("mobile_reviews", MapsKt.mutableMapOf(TuplesKt.to("days_from_last_review", Integer.valueOf(i))), null);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ReviewCashInvestmentStylePortfolio;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ReviewCashInvestmentStylePortfolio extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ReviewCashInvestmentStylePortfolio() {
            super("review_cash_investment_style_portfolio", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ServiceAvailabilityCheck;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ServiceAvailabilityCheck extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceAvailabilityCheck() {
            super("service_availability_check", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$TradeAmountFxCurrency;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TradeAmountFxCurrency extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public TradeAmountFxCurrency() {
            super("trade_amount_fx_currency", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicContactUs;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ThematicContactUs extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ThematicContactUs() {
            super("thematic_contactUs", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicCreatePortfolioMpo;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ThematicCreatePortfolioMpo extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ThematicCreatePortfolioMpo() {
            super("thematic_create_portfolio_mpo", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicInvesting;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ThematicInvesting extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ThematicInvesting() {
            super("thematic_investing", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicSortedThemes;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "SortedThemesContract", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ThematicSortedThemes extends Feature {
        public static final int $stable = 8;

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ%\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\b\u0017R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicSortedThemes$SortedThemesContract;", "", "themes", "", "", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getThemes$annotations", "()V", "getThemes", "()Ljava/util/List;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final class SortedThemesContract {

            @SerializedName("themes")
            private final List<String> themes;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.Feature$ThematicSortedThemes$SortedThemesContract$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = Feature.ThematicSortedThemes.SortedThemesContract._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ArrayListSerializer(StringSerializer.INSTANCE);
            }

            @SerialName("themes")
            public static /* synthetic */ void getThemes$annotations() {
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicSortedThemes$SortedThemesContract$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$ThematicSortedThemes$SortedThemesContract;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<SortedThemesContract> serializer() {
                    return Feature$ThematicSortedThemes$SortedThemesContract$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ SortedThemesContract(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 != (i & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 1, Feature$ThematicSortedThemes$SortedThemesContract$$serializer.INSTANCE.getDescriptor());
                }
                this.themes = list;
            }

            public SortedThemesContract(List<String> themes) {
                Intrinsics.checkNotNullParameter(themes, "themes");
                this.themes = themes;
            }

            public final List<String> getThemes() {
                return this.themes;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ThematicSortedThemes() {
            super("thematic_sorted_themes", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$ValueBreakdown;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ValueBreakdown extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ValueBreakdown() {
            super("value_breakdown", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XOProducts;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class XOProducts extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public XOProducts() {
            super("xo_products", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsuranceEnabled;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class LifeInsuranceEnabled extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public LifeInsuranceEnabled() {
            super("life_insurance_r1", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsurancePortfolioHistory;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class LifeInsurancePortfolioHistory extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public LifeInsurancePortfolioHistory() {
            super("life_insurance_portfolio_history", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsuranceAddFunds;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class LifeInsuranceAddFunds extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public LifeInsuranceAddFunds() {
            super("life_insurance_portfolio_add_funds", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$LifeInsuranceLineA;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class LifeInsuranceLineA extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public LifeInsuranceLineA() {
            super("life_insurance_line_a", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$TwVsMw;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TwVsMw extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public TwVsMw() {
            super("tw_vs_mw", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$PastAndFutureReturns;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PastAndFutureReturns extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PastAndFutureReturns() {
            super("past_and_future_returns", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BenchmarkComparison;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BenchmarkComparison extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public BenchmarkComparison() {
            super("benchmark_comparison", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$IssuerPromoFreeFees;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class IssuerPromoFreeFees extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public IssuerPromoFreeFees() {
            super("issuers_promo_free_fees", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "Config", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CuratedCollections extends Feature {
        public static final int $stable = 8;

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0014\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;", "", "uuid", "", "showInAll", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUuid$annotations", "()V", "getUuid", "()Ljava/lang/String;", "getShowInAll$annotations", "getShowInAll", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class Config {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @SerializedName("showInAll")
            private final Boolean showInAll;

            @SerializedName("uuid")
            private final String uuid;

            public static /* synthetic */ Config copy$default(Config config, String str, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = config.uuid;
                }
                if ((i & 2) != 0) {
                    bool = config.showInAll;
                }
                return config.copy(str, bool);
            }

            @SerialName("showInAll")
            public static /* synthetic */ void getShowInAll$annotations() {
            }

            @SerialName("uuid")
            public static /* synthetic */ void getUuid$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final String getUuid() {
                return this.uuid;
            }

            /* renamed from: component2, reason: from getter */
            public final Boolean getShowInAll() {
                return this.showInAll;
            }

            public final Config copy(String uuid, Boolean showInAll) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                return new Config(uuid, showInAll);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Config)) {
                    return false;
                }
                Config config = (Config) other;
                return Intrinsics.areEqual(this.uuid, config.uuid) && Intrinsics.areEqual(this.showInAll, config.showInAll);
            }

            public int hashCode() {
                int hashCode = this.uuid.hashCode() * 31;
                Boolean bool = this.showInAll;
                return hashCode + (bool == null ? 0 : bool.hashCode());
            }

            public String toString() {
                return "Config(uuid=" + this.uuid + ", showInAll=" + this.showInAll + ")";
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Config> serializer() {
                    return Feature$CuratedCollections$Config$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Config(int i, String str, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, Feature$CuratedCollections$Config$$serializer.INSTANCE.getDescriptor());
                }
                this.uuid = str;
                this.showInAll = bool;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_playStoreRelease(Config self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.uuid);
                output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.showInAll);
            }

            public Config(String uuid, Boolean bool) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.uuid = uuid;
                this.showInAll = bool;
            }

            public final Boolean getShowInAll() {
                return this.showInAll;
            }

            public final String getUuid() {
                return this.uuid;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CuratedCollections() {
            super("curated_collection_config", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionProduct;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CollectionProduct extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public CollectionProduct() {
            super("collection_product", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionsExploreProduct;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "Config", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CollectionsExploreProduct extends Feature {
        public static final int $stable = 8;

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionsExploreProduct$Config;", "", "giaCollectionId", "", "isaCollectionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGiaCollectionId$annotations", "()V", "getGiaCollectionId", "()Ljava/lang/String;", "getIsaCollectionId$annotations", "getIsaCollectionId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class Config {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @SerializedName("gia_collection")
            private final String giaCollectionId;

            @SerializedName("isa_collection")
            private final String isaCollectionId;

            public static /* synthetic */ Config copy$default(Config config, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = config.giaCollectionId;
                }
                if ((i & 2) != 0) {
                    str2 = config.isaCollectionId;
                }
                return config.copy(str, str2);
            }

            @SerialName("gia_collection")
            public static /* synthetic */ void getGiaCollectionId$annotations() {
            }

            @SerialName("isa_collection")
            public static /* synthetic */ void getIsaCollectionId$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final String getGiaCollectionId() {
                return this.giaCollectionId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getIsaCollectionId() {
                return this.isaCollectionId;
            }

            public final Config copy(String giaCollectionId, String isaCollectionId) {
                return new Config(giaCollectionId, isaCollectionId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Config)) {
                    return false;
                }
                Config config = (Config) other;
                return Intrinsics.areEqual(this.giaCollectionId, config.giaCollectionId) && Intrinsics.areEqual(this.isaCollectionId, config.isaCollectionId);
            }

            public int hashCode() {
                String str = this.giaCollectionId;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.isaCollectionId;
                return hashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Config(giaCollectionId=" + this.giaCollectionId + ", isaCollectionId=" + this.isaCollectionId + ")";
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionsExploreProduct$Config$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CollectionsExploreProduct$Config;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Config> serializer() {
                    return Feature$CollectionsExploreProduct$Config$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Config(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, Feature$CollectionsExploreProduct$Config$$serializer.INSTANCE.getDescriptor());
                }
                this.giaCollectionId = str;
                this.isaCollectionId = str2;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_playStoreRelease(Config self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.giaCollectionId);
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.isaCollectionId);
            }

            public Config(String str, String str2) {
                this.giaCollectionId = str;
                this.isaCollectionId = str2;
            }

            public final String getGiaCollectionId() {
                return this.giaCollectionId;
            }

            public final String getIsaCollectionId() {
                return this.isaCollectionId;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CollectionsExploreProduct() {
            super("collections_explore_product_config", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$BlockTrading;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BlockTrading extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public BlockTrading() {
            super("block_trading", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoFreeTradesPromo;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class XoFreeTradesPromo extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public XoFreeTradesPromo() {
            super("xo_free_trades_promo", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$SellingPointsEmptyPortfolio;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SellingPointsEmptyPortfolio extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public SellingPointsEmptyPortfolio() {
            super("selling_points_empty_portfolio", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$RecurringPlan;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RecurringPlan extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public RecurringPlan() {
            super("recurring_plan", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$SippV2;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SippV2 extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public SippV2() {
            super("sipp_v2", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$SippV2MigrationMessage;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SippV2MigrationMessage extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public SippV2MigrationMessage() {
            super("sipp_v2_migration_messages", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$RegularInvestementsPayment;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RegularInvestementsPayment extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public RegularInvestementsPayment() {
            super("regular_investements_payment", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$W8BenForm;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class W8BenForm extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public W8BenForm() {
            super("w8ben_autocertification", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$PortfolioDetailsAiReport;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioDetailsAiReport extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioDetailsAiReport() {
            super("portfolio_details_ai_report", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacForecast;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class XoPacForecast extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public XoPacForecast() {
            super("xo_pac_forecast", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$DashboardDeeplink;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DashboardDeeplink extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardDeeplink() {
            super("mgm_dashboard_deeplink", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoEtnAppropriateness;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class XoEtnAppropriateness extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public XoEtnAppropriateness() {
            super("etn_appropriateness", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoAdvancedFilters;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class XoAdvancedFilters extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public XoAdvancedFilters() {
            super("xo_advanced_filters", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "Config", "Value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InviteAFriendBadgeMode extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public InviteAFriendBadgeMode() {
            super("mgm_icon_alert", null, 2, 0 == true ? 1 : 0);
        }

        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Config;", "", TypedValues.Custom.S_STRING, "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getString$annotations", "()V", "getString", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class Config {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String string;

            public static /* synthetic */ Config copy$default(Config config, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = config.string;
                }
                return config.copy(str);
            }

            @Serializable
            public static /* synthetic */ void getString$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final String getString() {
                return this.string;
            }

            public final Config copy(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return new Config(string);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Config) && Intrinsics.areEqual(this.string, ((Config) other).string);
            }

            public int hashCode() {
                return this.string.hashCode();
            }

            public String toString() {
                return "Config(string=" + this.string + ")";
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Config$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Config;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Config> serializer() {
                    return Feature$InviteAFriendBadgeMode$Config$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Config(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 != (i & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 1, Feature$InviteAFriendBadgeMode$Config$$serializer.INSTANCE.getDescriptor());
                }
                this.string = str;
            }

            public Config(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                this.string = string;
            }

            public final String getString() {
                return this.string;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Value;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "WithText", "WithoutText", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final class Value {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Value[] $VALUES;
            private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;

            @SerializedName("off")
            @SerialName("off")
            public static final Value Off = new Value("Off", 0);

            @SerializedName("with_text")
            @SerialName("with_text")
            public static final Value WithText = new Value("WithText", 1);

            @SerializedName("without_text")
            @SerialName("without_text")
            public static final Value WithoutText = new Value("WithoutText", 2);

            private static final /* synthetic */ Value[] $values() {
                return new Value[]{Off, WithText, WithoutText};
            }

            public static EnumEntries<Value> getEntries() {
                return $ENTRIES;
            }

            public static Value valueOf(String str) {
                return (Value) Enum.valueOf(Value.class, str);
            }

            public static Value[] values() {
                return (Value[]) $VALUES.clone();
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Value$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Value;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private final /* synthetic */ KSerializer get$cachedSerializer() {
                    return (KSerializer) Value.$cachedSerializer$delegate.getValue();
                }

                public final KSerializer<Value> serializer() {
                    return get$cachedSerializer();
                }
            }

            private Value(String str, int i) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.core.facilities.featureproviding.Feature.InviteAFriendBadgeMode.Value", values(), new String[]{"off", "with_text", "without_text"}, new Annotation[][]{null, null, null}, null);
            }

            static {
                Value[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
                $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.Feature$InviteAFriendBadgeMode$Value$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        KSerializer _init_$_anonymous_;
                        _init_$_anonymous_ = Feature.InviteAFriendBadgeMode.Value._init_$_anonymous_();
                        return _init_$_anonymous_;
                    }
                });
            }
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "Value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class XoPacNewUsersCta extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta$Value;", "", "<init>", "(Ljava/lang/String;I)V", "OpenAccount", "Discover", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final class Value {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Value[] $VALUES;
            private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;

            @SerializedName("open-account")
            @SerialName("open-account")
            public static final Value OpenAccount = new Value("OpenAccount", 0);

            @SerializedName("discover")
            @SerialName("discover")
            public static final Value Discover = new Value("Discover", 1);

            private static final /* synthetic */ Value[] $values() {
                return new Value[]{OpenAccount, Discover};
            }

            public static EnumEntries<Value> getEntries() {
                return $ENTRIES;
            }

            public static Value valueOf(String str) {
                return (Value) Enum.valueOf(Value.class, str);
            }

            public static Value[] values() {
                return (Value[]) $VALUES.clone();
            }

            /* compiled from: Feature.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta$Value$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta$Value;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private final /* synthetic */ KSerializer get$cachedSerializer() {
                    return (KSerializer) Value.$cachedSerializer$delegate.getValue();
                }

                public final KSerializer<Value> serializer() {
                    return get$cachedSerializer();
                }
            }

            private Value(String str, int i) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.core.facilities.featureproviding.Feature.XoPacNewUsersCta.Value", values(), new String[]{"open-account", "discover"}, new Annotation[][]{null, null}, null);
            }

            static {
                Value[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
                $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.Feature$XoPacNewUsersCta$Value$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        KSerializer _init_$_anonymous_;
                        _init_$_anonymous_ = Feature.XoPacNewUsersCta.Value._init_$_anonymous_();
                        return _init_$_anonymous_;
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public XoPacNewUsersCta() {
            super("xo_pac_new_users_cta", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendInvoicePage;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InviteAFriendInvoicePage extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public InviteAFriendInvoicePage() {
            super("mgm_invoice_page", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteFriendPortfolioPerformanceBreakdown;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InviteFriendPortfolioPerformanceBreakdown extends Feature {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public InviteFriendPortfolioPerformanceBreakdown() {
            super("mgm_portfolio_performance_breakdown", null, 2, 0 == true ? 1 : 0);
        }
    }
}
