package com.moneyfarm.core.utils;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.utils.MfTimeUtil;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.messages.iam.j;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PreferencesManager.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 s2\u00020\u0001:\u0001sB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bJ\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\u0015J\b\u0010\u001a\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u001b\u001a\u00020\u0015J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001f\u001a\u00020\u0015J\u0006\u0010 \u001a\u00020\u000fJ\u0006\u0010!\u001a\u00020\u0015J\u0006\u0010\"\u001a\u00020\u0015J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u000fJ\u0006\u0010%\u001a\u00020\u0015J\u0006\u0010&\u001a\u00020\u000fJ\u0006\u0010'\u001a\u00020\u000fJ\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\u0015J\u0006\u0010+\u001a\u00020\u000fJ\u0006\u0010,\u001a\u00020\u0015J\u0006\u0010-\u001a\u00020\u0015J\u0006\u0010.\u001a\u00020\u000fJ\u0006\u0010/\u001a\u00020\u0015J\u0006\u00100\u001a\u00020\u0015J\u0006\u00101\u001a\u00020\u000fJ\u0006\u00102\u001a\u00020\u0015J\u0006\u00103\u001a\u00020\u0015J\b\u00104\u001a\u0004\u0018\u000105J\u000e\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u000205J\u0006\u00108\u001a\u00020\u0015J\u0006\u00109\u001a\u00020\u000fJ\u000e\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u000fJ\u0006\u0010<\u001a\u00020\u000fJ\u000e\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u000fJ\u0006\u0010?\u001a\u00020\u0015J\u0006\u0010@\u001a\u00020\u000fJ\u000e\u0010A\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u000fJ\u0006\u0010B\u001a\u00020\u0015J\u0006\u0010C\u001a\u00020\u000fJ\u0006\u0010D\u001a\u00020\u0015J\u0006\u0010E\u001a\u00020\u0015J\u0006\u0010F\u001a\u00020\u000fJ\u0006\u0010G\u001a\u00020\u0015J\u0006\u0010H\u001a\u00020\u0015J\u0006\u0010I\u001a\u00020\u000fJ\u0006\u0010J\u001a\u00020\u0015J\u0006\u0010K\u001a\u00020\u0015J\u0006\u0010L\u001a\u00020\u000fJ\u0006\u0010M\u001a\u00020\u0015J\u0006\u0010N\u001a\u00020\u0015J\u0006\u0010O\u001a\u00020\u000fJ\u0006\u0010P\u001a\u00020\u0015J\u0006\u0010Q\u001a\u00020\u0015J\u0006\u0010R\u001a\u00020\u000fJ\u0006\u0010S\u001a\u00020\u0015J\u0006\u0010T\u001a\u00020\u0015J\u0006\u0010U\u001a\u00020\u000fJ\u0006\u0010V\u001a\u00020\u0015J\u0006\u0010W\u001a\u00020\u0015J\u0006\u0010X\u001a\u00020\u000fJ\u0006\u0010Y\u001a\u00020\u0015J\u0006\u0010Z\u001a\u00020\u0015J\u0006\u0010[\u001a\u00020\u000fJ\u0006\u0010\\\u001a\u00020\u0015J\u0006\u0010]\u001a\u00020\u0015J\u0006\u0010^\u001a\u00020\u0018J\u0010\u0010_\u001a\u00020\u00152\b\u0010`\u001a\u0004\u0018\u00010\u0018J\b\u0010a\u001a\u0004\u0018\u00010\u0018J\u000e\u0010b\u001a\u00020\u00152\u0006\u0010c\u001a\u00020)J\u0006\u0010d\u001a\u00020)J\u0006\u0010e\u001a\u00020\u0015J\u0006\u0010f\u001a\u00020\u0015J\u0006\u0010g\u001a\u00020\u000fJ\u0006\u0010h\u001a\u00020\u0015J\u0006\u0010i\u001a\u00020\u0015J\u0006\u0010j\u001a\u00020\u000fJ\u0006\u0010k\u001a\u00020\u0015J\u0015\u0010l\u001a\u0004\u0018\u00010m2\u0006\u0010n\u001a\u00020o¢\u0006\u0002\u0010pJ\u0016\u0010q\u001a\u00020\u00152\u0006\u0010n\u001a\u00020o2\u0006\u0010r\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006t"}, d2 = {"Lcom/moneyfarm/core/utils/PreferencesManager;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "mPortfolioPerformanceTypeLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/data/enum/PerformanceType;", "portfolioPerformanceTypeLiveData", "Landroidx/lifecycle/LiveData;", "getPortfolioPerformanceTypeLiveData", "()Landroidx/lifecycle/LiveData;", "mprivateModeFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "privateModeFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPrivateModeFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "setPortfolioPerformanceType", "", "performanceType", "getLegacyPortfolioPerformanceTypeKey", "", "removeLegacyPortfolioPerformanceType", "getPortfolioPerformanceType", "removePortfolioPerformanceType", "getLoggedInEmail", "storeLoggedInEmail", "email", "removeLoggedInEmail", "shouldAskForNotificationsPermission", "disableAskNotificationsPermission", "removeAskForNotificationsPermissionPreference", "storeUseFingerprint", "use", "removeUseFingerprint", "useFingerprint", "canAskForReview", "getDaysFromLastReview", "", "setLastPromptReview", "canAskForMfaDeviceEnroll", "setLastMfaDeviceEnrollPrompt", "removeLastMfaDeviceEnrollPrompt", "showInAppUpdatePrompt", "setInAppUpdatePrompted", "removeInAppUpdatePrompt", "isISABannerDismissed", "setISABannerDismissed", "setISABannerNotDismissed", "getDateLatestArticleWatched", "Ljava/util/Date;", "setDateLatestArticleWatched", "publicationDate", "removeDateLatestArticleWatched", "getPrivateModeEnabled", "setPrivateModeEnabled", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "isRecurringInvestmentCardDismissed", "setRecurringInvestmentCardDismissed", j.g, "removeRecurringInvestmentCardDismissed", "isPerformanceFeatureAlertDismissed", "setPerformanceFeatureAlertDismissed", "removePerformanceFeatureAlertDismissed", "shouldShowStoryHint", "setStoryHintDismissed", "removeStoryHintDismissed", "isThematicInvestingBannerDismissed", "setThematicInvestingBannerDismissed", "removeThematicInvestingBannerDismissed", "isJisaBannerDismissed", "setJisaBannerDismissed", "removeJisaBannerDismissed", "isLiquidityPlusBannerDismissed", "setLiquidityPlusBannerDismissed", "removeLiquidityPlusBannerDismissed", "isESGBannerCardDismissed", "setESGBannerCardDismissed", "removeESGBannerCardDismissed", "isIsaCashBannerDismissed", "setIsaCashBannerDismissed", "removeIsaCashBannerDismissed", "isLifeInsuranceBannerDismissed", "setLifeInsuranceBannerDismissed", "removeLifeInsuranceBannerDismissed", "isShareInvestingBannerDismissed", "setShareInvestingBannerDismissed", "removeShareInvestingBannerDismissed", "isAdviceAndExecutionBannerDismissed", "setAdviceAndExecutionBannerDismissed", "removeAdviceAndExecutionBannerDismissed", "getUniqueDeviceID", "setGuestId", "id", "getGuestId", "setAppCompatDelegateNightMode", "mode", "getAppCompatDelegateNightMode", "removeAppCompatDelegateNightMode", "setJustSignedUp", "getJustSignedUp", "removeJustSignedUp", "setFADInfoShown", "getFADInfoShown", "removeFADInfoShown", "getGenericBannerDismissed", "", "genericBannerKey", "Lcom/moneyfarm/core/utils/GenericBannerKey;", "(Lcom/moneyfarm/core/utils/GenericBannerKey;)Ljava/lang/Long;", "setGenericBannerDismissed", "value", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PreferencesManager {
    private final MutableLiveData<PerformanceType> mPortfolioPerformanceTypeLiveData;
    private final MutableStateFlow<Boolean> mprivateModeFlow;
    private final SharedPreferences sharedPreferences;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final PerformanceType DEFAULT_PORTFOLIO_PERFORMANCE_TYPE = PerformanceType.MoneyWeighted;

    public PreferencesManager(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        MutableLiveData<PerformanceType> mutableLiveData = new MutableLiveData<>();
        this.mPortfolioPerformanceTypeLiveData = mutableLiveData;
        this.mprivateModeFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(getPrivateModeEnabled()));
        mutableLiveData.setValue(getPortfolioPerformanceType());
    }

    /* compiled from: PreferencesManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/core/utils/PreferencesManager$Companion;", "", "<init>", "()V", "DEFAULT_PORTFOLIO_PERFORMANCE_TYPE", "Lcom/moneyfarm/data/enum/PerformanceType;", "getDEFAULT_PORTFOLIO_PERFORMANCE_TYPE", "()Lcom/moneyfarm/data/enum/PerformanceType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PerformanceType getDEFAULT_PORTFOLIO_PERFORMANCE_TYPE() {
            return PreferencesManager.DEFAULT_PORTFOLIO_PERFORMANCE_TYPE;
        }
    }

    public final LiveData<PerformanceType> getPortfolioPerformanceTypeLiveData() {
        return this.mPortfolioPerformanceTypeLiveData;
    }

    public final StateFlow<Boolean> getPrivateModeFlow() {
        return this.mprivateModeFlow;
    }

    public final void setPortfolioPerformanceType(PerformanceType performanceType) {
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putString(IConstantsKt.SH_PREF_PORTFOLIO_PERFORMANCE, performanceType.getKey());
        edit.apply();
        this.mPortfolioPerformanceTypeLiveData.setValue(performanceType);
    }

    public final String getLegacyPortfolioPerformanceTypeKey() {
        return this.sharedPreferences.getString(IConstantsKt.SH_PREF_PORTFOLIO_PERFORMANCE_LEGACY, null);
    }

    public final void removeLegacyPortfolioPerformanceType() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_PORTFOLIO_PERFORMANCE_LEGACY);
        edit.apply();
    }

    public final PerformanceType getPortfolioPerformanceType() {
        PerformanceType performanceType;
        String string = this.sharedPreferences.getString(IConstantsKt.SH_PREF_PORTFOLIO_PERFORMANCE, DEFAULT_PORTFOLIO_PERFORMANCE_TYPE.getKey());
        PerformanceType[] values = PerformanceType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                performanceType = null;
                break;
            }
            performanceType = values[i];
            PerformanceType performanceType2 = performanceType;
            if (string != null && StringsKt.equals(string, performanceType2.getKey(), true)) {
                break;
            }
            i++;
        }
        return performanceType;
    }

    public final void removePortfolioPerformanceType() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_PORTFOLIO_PERFORMANCE);
        edit.apply();
    }

    public final String getLoggedInEmail() {
        return this.sharedPreferences.getString(IConstantsKt.SH_PREF_LOGIN_EMAIL, null);
    }

    public final void storeLoggedInEmail(String email) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putString(IConstantsKt.SH_PREF_LOGIN_EMAIL, email);
        edit.apply();
    }

    public final void removeLoggedInEmail() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_LOGIN_EMAIL);
        edit.apply();
    }

    public final boolean shouldAskForNotificationsPermission() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_ASK_FOR_NOTIFICATIONS_PERMISSION, Build.VERSION.SDK_INT >= 33);
    }

    public final void disableAskNotificationsPermission() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_ASK_FOR_NOTIFICATIONS_PERMISSION, false);
        edit.apply();
    }

    public final void removeAskForNotificationsPermissionPreference() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_ASK_FOR_NOTIFICATIONS_PERMISSION);
        edit.apply();
    }

    public final void storeUseFingerprint(boolean use) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_USE_FINGERPRINT, use);
        edit.apply();
    }

    public final void removeUseFingerprint() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_USE_FINGERPRINT);
        edit.apply();
    }

    public final boolean useFingerprint() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_USE_FINGERPRINT, false);
    }

    public final boolean canAskForReview() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        long j = this.sharedPreferences.getLong(IConstantsKt.SH_PREF_ASK_FOR_REVIEW_FIRST_CHECK, Long.MIN_VALUE);
        if (j != Long.MIN_VALUE) {
            return j + IConstantsKt.ASK_FOR_REVIEW_FIRST_PROMPT_DELAY <= timeInMillis;
        }
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putLong(IConstantsKt.SH_PREF_ASK_FOR_REVIEW_FIRST_CHECK, timeInMillis);
        edit.apply();
        return false;
    }

    public final int getDaysFromLastReview() {
        long j = this.sharedPreferences.getLong(IConstantsKt.SH_PREF_ASK_FOR_REVIEW_LAST_PROMPT, -1L);
        return j < 0 ? (int) j : MfTimeUtil.INSTANCE.getCountDownValues(new Date(), new Date(j)).getDays();
    }

    public final void setLastPromptReview() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putLong(IConstantsKt.SH_PREF_ASK_FOR_REVIEW_LAST_PROMPT, Calendar.getInstance().getTimeInMillis());
        edit.apply();
    }

    public final boolean canAskForMfaDeviceEnroll() {
        return this.sharedPreferences.getLong(IConstantsKt.SH_PREF_MFA_DEVICE_ENROLL_LAST_PROMPT, Long.MIN_VALUE) + IConstantsKt.MFA_DEVICE_ENROLL_PROMPTS_INTERVAL <= Calendar.getInstance().getTimeInMillis();
    }

    public final void setLastMfaDeviceEnrollPrompt() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putLong(IConstantsKt.SH_PREF_MFA_DEVICE_ENROLL_LAST_PROMPT, Calendar.getInstance().getTimeInMillis());
        edit.apply();
    }

    public final void removeLastMfaDeviceEnrollPrompt() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_MFA_DEVICE_ENROLL_LAST_PROMPT);
        edit.apply();
    }

    public final boolean showInAppUpdatePrompt() {
        long j = this.sharedPreferences.getLong(IConstantsKt.SH_PREF_IN_APP_UPDATE_LAST_PROMPT, Long.MIN_VALUE);
        return j == Long.MIN_VALUE || j + 86400000 <= Calendar.getInstance().getTimeInMillis();
    }

    public final void setInAppUpdatePrompted() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putLong(IConstantsKt.SH_PREF_IN_APP_UPDATE_LAST_PROMPT, Calendar.getInstance().getTimeInMillis());
        edit.apply();
    }

    public final void removeInAppUpdatePrompt() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_IN_APP_UPDATE_LAST_PROMPT);
        edit.apply();
    }

    public final boolean isISABannerDismissed() {
        return Calendar.getInstance().get(1) == this.sharedPreferences.getInt(IConstantsKt.SH_PREF_ISA_BANNER_DISMISSED_YEAR, -1);
    }

    public final void setISABannerDismissed() {
        Calendar calendar = Calendar.getInstance();
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putInt(IConstantsKt.SH_PREF_ISA_BANNER_DISMISSED_YEAR, calendar.get(1));
        edit.apply();
    }

    public final void setISABannerNotDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_ISA_BANNER_DISMISSED_YEAR);
        edit.apply();
    }

    public final Date getDateLatestArticleWatched() {
        long j = this.sharedPreferences.getLong(IConstantsKt.SH_PREF_DATE_LATEST_ARTICLE_WATCHED, -1L);
        if (j > 0) {
            return new Date(j);
        }
        return null;
    }

    public final void setDateLatestArticleWatched(Date publicationDate) {
        Intrinsics.checkNotNullParameter(publicationDate, "publicationDate");
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putLong(IConstantsKt.SH_PREF_DATE_LATEST_ARTICLE_WATCHED, publicationDate.getTime());
        edit.apply();
    }

    public final void removeDateLatestArticleWatched() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_DATE_LATEST_ARTICLE_WATCHED);
        edit.apply();
    }

    public final boolean getPrivateModeEnabled() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_PRIVATE_MODE_ENABLED, false);
    }

    public final void setPrivateModeEnabled(boolean enabled) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_PRIVATE_MODE_ENABLED, enabled);
        edit.apply();
        this.mprivateModeFlow.setValue(Boolean.valueOf(enabled));
    }

    public final boolean isRecurringInvestmentCardDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_RECURRING_INVESTMENT_DISMISSED, false);
    }

    public final void setRecurringInvestmentCardDismissed(boolean dismissed) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_RECURRING_INVESTMENT_DISMISSED, dismissed);
        edit.apply();
    }

    public final void removeRecurringInvestmentCardDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_RECURRING_INVESTMENT_DISMISSED);
        edit.apply();
    }

    public final boolean isPerformanceFeatureAlertDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_PERFORMANCE_FEATURE_ALERT_DISMISSED, false);
    }

    public final void setPerformanceFeatureAlertDismissed(boolean dismissed) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_PERFORMANCE_FEATURE_ALERT_DISMISSED, dismissed);
        edit.apply();
    }

    public final void removePerformanceFeatureAlertDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_PERFORMANCE_FEATURE_ALERT_DISMISSED);
        edit.apply();
    }

    public final boolean shouldShowStoryHint() {
        return this.sharedPreferences.getLong(IConstantsKt.SH_PREF_STORY_HINT_DISMISS_DATE, -1L) == -1;
    }

    public final void setStoryHintDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putLong(IConstantsKt.SH_PREF_STORY_HINT_DISMISS_DATE, Calendar.getInstance().getTimeInMillis());
        edit.apply();
    }

    public final void removeStoryHintDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_STORY_HINT_DISMISS_DATE);
        edit.apply();
    }

    public final boolean isThematicInvestingBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_THEMATICS_INVESTING_STORY_DISMISSED, false);
    }

    public final void setThematicInvestingBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_THEMATICS_INVESTING_STORY_DISMISSED, true);
        edit.apply();
    }

    public final void removeThematicInvestingBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_THEMATICS_INVESTING_STORY_DISMISSED);
        edit.apply();
    }

    public final boolean isJisaBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_JISA_STORY_DISMISSED, false);
    }

    public final void setJisaBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_JISA_STORY_DISMISSED, true);
        edit.apply();
    }

    public final void removeJisaBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_JISA_STORY_DISMISSED);
        edit.apply();
    }

    public final boolean isLiquidityPlusBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_LIQUIDITY_PLUS_BANNER_DISMISSED, false);
    }

    public final void setLiquidityPlusBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_LIQUIDITY_PLUS_BANNER_DISMISSED, true);
        edit.apply();
    }

    public final void removeLiquidityPlusBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_LIQUIDITY_PLUS_BANNER_DISMISSED);
        edit.apply();
    }

    public final boolean isESGBannerCardDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_ESG_STORY_DISMISSED, false);
    }

    public final void setESGBannerCardDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_ESG_STORY_DISMISSED, true);
        edit.apply();
    }

    public final void removeESGBannerCardDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_ESG_STORY_DISMISSED);
        edit.apply();
    }

    public final boolean isIsaCashBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_ISA_CASH_BANNER_DISMISSED, false);
    }

    public final void setIsaCashBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_ISA_CASH_BANNER_DISMISSED, true);
        edit.apply();
    }

    public final void removeIsaCashBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_ISA_CASH_BANNER_DISMISSED);
        edit.apply();
    }

    public final boolean isLifeInsuranceBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_LIFE_INSURANCE_STORY_DISMISSED, false);
    }

    public final void setLifeInsuranceBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_LIFE_INSURANCE_STORY_DISMISSED, true);
        edit.apply();
    }

    public final void removeLifeInsuranceBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_LIFE_INSURANCE_STORY_DISMISSED);
        edit.apply();
    }

    public final boolean isShareInvestingBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_SHARE_INVESTING_STORY_DISMISSED, false);
    }

    public final void setShareInvestingBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_SHARE_INVESTING_STORY_DISMISSED, true);
        edit.apply();
    }

    public final void removeShareInvestingBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_SHARE_INVESTING_STORY_DISMISSED);
        edit.apply();
    }

    public final boolean isAdviceAndExecutionBannerDismissed() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_ADVICE_AND_EXECUTION_STORY_DISMISSED, false);
    }

    public final void setAdviceAndExecutionBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_ADVICE_AND_EXECUTION_STORY_DISMISSED, true);
        edit.apply();
    }

    public final void removeAdviceAndExecutionBannerDismissed() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_ADVICE_AND_EXECUTION_STORY_DISMISSED);
        edit.apply();
    }

    public final String getUniqueDeviceID() {
        String string = this.sharedPreferences.getString(IConstantsKt.SH_PREF_UNIQUE_DEVICE_ID, null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putString(IConstantsKt.SH_PREF_UNIQUE_DEVICE_ID, uuid);
        edit.apply();
        return uuid;
    }

    public final void setGuestId(String id) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putString(IConstantsKt.SH_PREF_GUEST_ID, id);
        edit.apply();
    }

    public final String getGuestId() {
        return this.sharedPreferences.getString(IConstantsKt.SH_PREF_GUEST_ID, null);
    }

    public final void setAppCompatDelegateNightMode(int mode) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putInt(IConstantsKt.SH_PREF_NIGHT_MODE, mode);
        edit.apply();
    }

    public final int getAppCompatDelegateNightMode() {
        int i = this.sharedPreferences.getInt(IConstantsKt.SH_PREF_NIGHT_MODE, -1);
        if (ArraysKt.contains(new Integer[]{-1, 1, 2}, Integer.valueOf(i))) {
            return i;
        }
        removeAppCompatDelegateNightMode();
        return -1;
    }

    public final void removeAppCompatDelegateNightMode() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_NIGHT_MODE);
        edit.apply();
    }

    public final void setJustSignedUp() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_JUST_SIGNED_UP, true);
        edit.apply();
    }

    public final boolean getJustSignedUp() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_JUST_SIGNED_UP, false);
    }

    public final void removeJustSignedUp() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_JUST_SIGNED_UP);
        edit.apply();
    }

    public final void setFADInfoShown() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(IConstantsKt.SH_PREF_FAD_INFO_VIEWED, true);
        edit.apply();
    }

    public final boolean getFADInfoShown() {
        return this.sharedPreferences.getBoolean(IConstantsKt.SH_PREF_FAD_INFO_VIEWED, false);
    }

    public final void removeFADInfoShown() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.remove(IConstantsKt.SH_PREF_FAD_INFO_VIEWED);
        edit.apply();
    }

    public final Long getGenericBannerDismissed(GenericBannerKey genericBannerKey) {
        Intrinsics.checkNotNullParameter(genericBannerKey, "genericBannerKey");
        Long valueOf = Long.valueOf(this.sharedPreferences.getLong(genericBannerKey.getKey(), -1L));
        if (valueOf.longValue() > 0) {
            return valueOf;
        }
        return null;
    }

    public final void setGenericBannerDismissed(GenericBannerKey genericBannerKey, boolean value) {
        Intrinsics.checkNotNullParameter(genericBannerKey, "genericBannerKey");
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        if (value) {
            edit.putLong(genericBannerKey.getKey(), Calendar.getInstance().getTimeInMillis());
        } else {
            edit.remove(genericBannerKey.getKey());
        }
        edit.apply();
    }
}
