package com.moneyfarm.core.facilities.tracking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TrackableScreen.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\bb\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bb¨\u0006c"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "", "<init>", "(Ljava/lang/String;I)V", "UnknownScreen", "Intro", "IntroPlatformPicker", "Signup", "SignupPassword", "Login", "LoginOtp", "LoginPushNotification", "LoginRecoveryCode", "LoginSMS", "LoginRecoveryCodeSummary", "ResetPassword", "Chat", "PINProtection", "PINCreation", "PINSetupPrompt", "Dashboard", "Blog", "BlogArticle", "Explore", "Consultant", "PortfolioDetails", "PortfolioComposition", "Discover", "DiscoverAdvice", "Insights", "PortfolioInstrument", "Invite", "Account", "AccountAbout", "AccountSecurity", "AccountSecurityMFA", "AccountRequirePasscode", "AccountFundingDetailsSelection", "AccountAdviceCentre", "AccountPortfolioRecommendation", "AccountDocuments", "AccountBilling", "AccountManageAccount", "ContactSupport", "ContactUs", "ActionPanel", "FeesBreakdown", "ActivityList", "ActivityFilters", "PortfolioEdit", "PortfolioRename", "AddFunds", "AddFundsIntro", "FundingDetailsBankAccounts", "FundingDetailsRecurringContributions", "FundingDetailsTransfers", "FundingDetailsWithdrawals", "ProductList", "ProductDetails", "PortfolioSelection", "PortfolioTransfer", "PortfolioPreviewFeeBrackets", "PortfolioPreviewFeeBreakdown", "PortfolioISATransferProvider", "PortfolioISATransferReferenceNumber", "PortfolioISATransferType", "PortfolioISATransferTotalValue", "PortfolioISATransferCurrentYearContributions", "PortfolioISATransferComposition", "PortfolioISATransferSummary", "PortfolioSIPPTransferProvider", "PortfolioSIPPTransferCustomProvider", "PortfolioSIPPTransferCustomProviderAddressList", "PortfolioSIPPTransferCustomProviderDataReview", "PortfolioSIPPTransferReferenceNumber", "PortfolioSIPPTransferAmount", "PortfolioSIPPTransferValuationDate", "PortfolioSIPPTransferSummary", "PortfolioSIPPTransferTermsAndConditions", "PortfolioSIPPTransferConfirmation", "JisaThirdPartyContributions", "MfaEnrollmentIntro", "MfaEnrollmentPasscode", "MfaEnrollmentNotificationsPermission", "MfaEnrollmentQRCode", "MfaEnrollmentAuthenticate", "MfaEnrollmentPhoneNumber", "MfaEnrollmentVerifySMS", "MfaEnrollmentRecoveryCode", "MfaEnrollmentCompleted", "MfaDisenrollmentIntro", "MfaDisenrollmentAuthenticate", "MfaDisenrollmentCompleted", "InvestibleCash", "Pension", "ApplyPromoCode", "Inbox", "RequiredActions", "SuitabilityAssessment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TrackableScreen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrackableScreen[] $VALUES;
    public static final TrackableScreen UnknownScreen = new TrackableScreen("UnknownScreen", 0);
    public static final TrackableScreen Intro = new TrackableScreen("Intro", 1);
    public static final TrackableScreen IntroPlatformPicker = new TrackableScreen("IntroPlatformPicker", 2);
    public static final TrackableScreen Signup = new TrackableScreen("Signup", 3);
    public static final TrackableScreen SignupPassword = new TrackableScreen("SignupPassword", 4);
    public static final TrackableScreen Login = new TrackableScreen("Login", 5);
    public static final TrackableScreen LoginOtp = new TrackableScreen("LoginOtp", 6);
    public static final TrackableScreen LoginPushNotification = new TrackableScreen("LoginPushNotification", 7);
    public static final TrackableScreen LoginRecoveryCode = new TrackableScreen("LoginRecoveryCode", 8);
    public static final TrackableScreen LoginSMS = new TrackableScreen("LoginSMS", 9);
    public static final TrackableScreen LoginRecoveryCodeSummary = new TrackableScreen("LoginRecoveryCodeSummary", 10);
    public static final TrackableScreen ResetPassword = new TrackableScreen("ResetPassword", 11);
    public static final TrackableScreen Chat = new TrackableScreen("Chat", 12);
    public static final TrackableScreen PINProtection = new TrackableScreen("PINProtection", 13);
    public static final TrackableScreen PINCreation = new TrackableScreen("PINCreation", 14);
    public static final TrackableScreen PINSetupPrompt = new TrackableScreen("PINSetupPrompt", 15);
    public static final TrackableScreen Dashboard = new TrackableScreen("Dashboard", 16);
    public static final TrackableScreen Blog = new TrackableScreen("Blog", 17);
    public static final TrackableScreen BlogArticle = new TrackableScreen("BlogArticle", 18);
    public static final TrackableScreen Explore = new TrackableScreen("Explore", 19);
    public static final TrackableScreen Consultant = new TrackableScreen("Consultant", 20);
    public static final TrackableScreen PortfolioDetails = new TrackableScreen("PortfolioDetails", 21);
    public static final TrackableScreen PortfolioComposition = new TrackableScreen("PortfolioComposition", 22);
    public static final TrackableScreen Discover = new TrackableScreen("Discover", 23);
    public static final TrackableScreen DiscoverAdvice = new TrackableScreen("DiscoverAdvice", 24);
    public static final TrackableScreen Insights = new TrackableScreen("Insights", 25);
    public static final TrackableScreen PortfolioInstrument = new TrackableScreen("PortfolioInstrument", 26);
    public static final TrackableScreen Invite = new TrackableScreen("Invite", 27);
    public static final TrackableScreen Account = new TrackableScreen("Account", 28);
    public static final TrackableScreen AccountAbout = new TrackableScreen("AccountAbout", 29);
    public static final TrackableScreen AccountSecurity = new TrackableScreen("AccountSecurity", 30);
    public static final TrackableScreen AccountSecurityMFA = new TrackableScreen("AccountSecurityMFA", 31);
    public static final TrackableScreen AccountRequirePasscode = new TrackableScreen("AccountRequirePasscode", 32);
    public static final TrackableScreen AccountFundingDetailsSelection = new TrackableScreen("AccountFundingDetailsSelection", 33);
    public static final TrackableScreen AccountAdviceCentre = new TrackableScreen("AccountAdviceCentre", 34);
    public static final TrackableScreen AccountPortfolioRecommendation = new TrackableScreen("AccountPortfolioRecommendation", 35);
    public static final TrackableScreen AccountDocuments = new TrackableScreen("AccountDocuments", 36);
    public static final TrackableScreen AccountBilling = new TrackableScreen("AccountBilling", 37);
    public static final TrackableScreen AccountManageAccount = new TrackableScreen("AccountManageAccount", 38);
    public static final TrackableScreen ContactSupport = new TrackableScreen("ContactSupport", 39);
    public static final TrackableScreen ContactUs = new TrackableScreen("ContactUs", 40);
    public static final TrackableScreen ActionPanel = new TrackableScreen("ActionPanel", 41);
    public static final TrackableScreen FeesBreakdown = new TrackableScreen("FeesBreakdown", 42);
    public static final TrackableScreen ActivityList = new TrackableScreen("ActivityList", 43);
    public static final TrackableScreen ActivityFilters = new TrackableScreen("ActivityFilters", 44);
    public static final TrackableScreen PortfolioEdit = new TrackableScreen("PortfolioEdit", 45);
    public static final TrackableScreen PortfolioRename = new TrackableScreen("PortfolioRename", 46);
    public static final TrackableScreen AddFunds = new TrackableScreen("AddFunds", 47);
    public static final TrackableScreen AddFundsIntro = new TrackableScreen("AddFundsIntro", 48);
    public static final TrackableScreen FundingDetailsBankAccounts = new TrackableScreen("FundingDetailsBankAccounts", 49);
    public static final TrackableScreen FundingDetailsRecurringContributions = new TrackableScreen("FundingDetailsRecurringContributions", 50);
    public static final TrackableScreen FundingDetailsTransfers = new TrackableScreen("FundingDetailsTransfers", 51);
    public static final TrackableScreen FundingDetailsWithdrawals = new TrackableScreen("FundingDetailsWithdrawals", 52);
    public static final TrackableScreen ProductList = new TrackableScreen("ProductList", 53);
    public static final TrackableScreen ProductDetails = new TrackableScreen("ProductDetails", 54);
    public static final TrackableScreen PortfolioSelection = new TrackableScreen("PortfolioSelection", 55);
    public static final TrackableScreen PortfolioTransfer = new TrackableScreen("PortfolioTransfer", 56);
    public static final TrackableScreen PortfolioPreviewFeeBrackets = new TrackableScreen("PortfolioPreviewFeeBrackets", 57);
    public static final TrackableScreen PortfolioPreviewFeeBreakdown = new TrackableScreen("PortfolioPreviewFeeBreakdown", 58);
    public static final TrackableScreen PortfolioISATransferProvider = new TrackableScreen("PortfolioISATransferProvider", 59);
    public static final TrackableScreen PortfolioISATransferReferenceNumber = new TrackableScreen("PortfolioISATransferReferenceNumber", 60);
    public static final TrackableScreen PortfolioISATransferType = new TrackableScreen("PortfolioISATransferType", 61);
    public static final TrackableScreen PortfolioISATransferTotalValue = new TrackableScreen("PortfolioISATransferTotalValue", 62);
    public static final TrackableScreen PortfolioISATransferCurrentYearContributions = new TrackableScreen("PortfolioISATransferCurrentYearContributions", 63);
    public static final TrackableScreen PortfolioISATransferComposition = new TrackableScreen("PortfolioISATransferComposition", 64);
    public static final TrackableScreen PortfolioISATransferSummary = new TrackableScreen("PortfolioISATransferSummary", 65);
    public static final TrackableScreen PortfolioSIPPTransferProvider = new TrackableScreen("PortfolioSIPPTransferProvider", 66);
    public static final TrackableScreen PortfolioSIPPTransferCustomProvider = new TrackableScreen("PortfolioSIPPTransferCustomProvider", 67);
    public static final TrackableScreen PortfolioSIPPTransferCustomProviderAddressList = new TrackableScreen("PortfolioSIPPTransferCustomProviderAddressList", 68);
    public static final TrackableScreen PortfolioSIPPTransferCustomProviderDataReview = new TrackableScreen("PortfolioSIPPTransferCustomProviderDataReview", 69);
    public static final TrackableScreen PortfolioSIPPTransferReferenceNumber = new TrackableScreen("PortfolioSIPPTransferReferenceNumber", 70);
    public static final TrackableScreen PortfolioSIPPTransferAmount = new TrackableScreen("PortfolioSIPPTransferAmount", 71);
    public static final TrackableScreen PortfolioSIPPTransferValuationDate = new TrackableScreen("PortfolioSIPPTransferValuationDate", 72);
    public static final TrackableScreen PortfolioSIPPTransferSummary = new TrackableScreen("PortfolioSIPPTransferSummary", 73);
    public static final TrackableScreen PortfolioSIPPTransferTermsAndConditions = new TrackableScreen("PortfolioSIPPTransferTermsAndConditions", 74);
    public static final TrackableScreen PortfolioSIPPTransferConfirmation = new TrackableScreen("PortfolioSIPPTransferConfirmation", 75);
    public static final TrackableScreen JisaThirdPartyContributions = new TrackableScreen("JisaThirdPartyContributions", 76);
    public static final TrackableScreen MfaEnrollmentIntro = new TrackableScreen("MfaEnrollmentIntro", 77);
    public static final TrackableScreen MfaEnrollmentPasscode = new TrackableScreen("MfaEnrollmentPasscode", 78);
    public static final TrackableScreen MfaEnrollmentNotificationsPermission = new TrackableScreen("MfaEnrollmentNotificationsPermission", 79);
    public static final TrackableScreen MfaEnrollmentQRCode = new TrackableScreen("MfaEnrollmentQRCode", 80);
    public static final TrackableScreen MfaEnrollmentAuthenticate = new TrackableScreen("MfaEnrollmentAuthenticate", 81);
    public static final TrackableScreen MfaEnrollmentPhoneNumber = new TrackableScreen("MfaEnrollmentPhoneNumber", 82);
    public static final TrackableScreen MfaEnrollmentVerifySMS = new TrackableScreen("MfaEnrollmentVerifySMS", 83);
    public static final TrackableScreen MfaEnrollmentRecoveryCode = new TrackableScreen("MfaEnrollmentRecoveryCode", 84);
    public static final TrackableScreen MfaEnrollmentCompleted = new TrackableScreen("MfaEnrollmentCompleted", 85);
    public static final TrackableScreen MfaDisenrollmentIntro = new TrackableScreen("MfaDisenrollmentIntro", 86);
    public static final TrackableScreen MfaDisenrollmentAuthenticate = new TrackableScreen("MfaDisenrollmentAuthenticate", 87);
    public static final TrackableScreen MfaDisenrollmentCompleted = new TrackableScreen("MfaDisenrollmentCompleted", 88);
    public static final TrackableScreen InvestibleCash = new TrackableScreen("InvestibleCash", 89);
    public static final TrackableScreen Pension = new TrackableScreen("Pension", 90);
    public static final TrackableScreen ApplyPromoCode = new TrackableScreen("ApplyPromoCode", 91);
    public static final TrackableScreen Inbox = new TrackableScreen("Inbox", 92);
    public static final TrackableScreen RequiredActions = new TrackableScreen("RequiredActions", 93);
    public static final TrackableScreen SuitabilityAssessment = new TrackableScreen("SuitabilityAssessment", 94);

    private static final /* synthetic */ TrackableScreen[] $values() {
        return new TrackableScreen[]{UnknownScreen, Intro, IntroPlatformPicker, Signup, SignupPassword, Login, LoginOtp, LoginPushNotification, LoginRecoveryCode, LoginSMS, LoginRecoveryCodeSummary, ResetPassword, Chat, PINProtection, PINCreation, PINSetupPrompt, Dashboard, Blog, BlogArticle, Explore, Consultant, PortfolioDetails, PortfolioComposition, Discover, DiscoverAdvice, Insights, PortfolioInstrument, Invite, Account, AccountAbout, AccountSecurity, AccountSecurityMFA, AccountRequirePasscode, AccountFundingDetailsSelection, AccountAdviceCentre, AccountPortfolioRecommendation, AccountDocuments, AccountBilling, AccountManageAccount, ContactSupport, ContactUs, ActionPanel, FeesBreakdown, ActivityList, ActivityFilters, PortfolioEdit, PortfolioRename, AddFunds, AddFundsIntro, FundingDetailsBankAccounts, FundingDetailsRecurringContributions, FundingDetailsTransfers, FundingDetailsWithdrawals, ProductList, ProductDetails, PortfolioSelection, PortfolioTransfer, PortfolioPreviewFeeBrackets, PortfolioPreviewFeeBreakdown, PortfolioISATransferProvider, PortfolioISATransferReferenceNumber, PortfolioISATransferType, PortfolioISATransferTotalValue, PortfolioISATransferCurrentYearContributions, PortfolioISATransferComposition, PortfolioISATransferSummary, PortfolioSIPPTransferProvider, PortfolioSIPPTransferCustomProvider, PortfolioSIPPTransferCustomProviderAddressList, PortfolioSIPPTransferCustomProviderDataReview, PortfolioSIPPTransferReferenceNumber, PortfolioSIPPTransferAmount, PortfolioSIPPTransferValuationDate, PortfolioSIPPTransferSummary, PortfolioSIPPTransferTermsAndConditions, PortfolioSIPPTransferConfirmation, JisaThirdPartyContributions, MfaEnrollmentIntro, MfaEnrollmentPasscode, MfaEnrollmentNotificationsPermission, MfaEnrollmentQRCode, MfaEnrollmentAuthenticate, MfaEnrollmentPhoneNumber, MfaEnrollmentVerifySMS, MfaEnrollmentRecoveryCode, MfaEnrollmentCompleted, MfaDisenrollmentIntro, MfaDisenrollmentAuthenticate, MfaDisenrollmentCompleted, InvestibleCash, Pension, ApplyPromoCode, Inbox, RequiredActions, SuitabilityAssessment};
    }

    public static EnumEntries<TrackableScreen> getEntries() {
        return $ENTRIES;
    }

    public static TrackableScreen valueOf(String str) {
        return (TrackableScreen) Enum.valueOf(TrackableScreen.class, str);
    }

    public static TrackableScreen[] values() {
        return (TrackableScreen[]) $VALUES.clone();
    }

    private TrackableScreen(String str, int i) {
    }

    static {
        TrackableScreen[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
