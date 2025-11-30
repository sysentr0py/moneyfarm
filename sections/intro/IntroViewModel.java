package com.moneyfarm.sections.intro;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.webkit.Profile;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.FirebaseRemoteConfigUtil;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.rudderstack.android.sdk.core.MessageType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IntroViewModel.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002NOB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010/\u001a\u00020\u001fJ\u0006\u00100\u001a\u00020\u001fJ\u0006\u00101\u001a\u00020\u001fJ\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000203J\u0006\u00105\u001a\u000203J\u0006\u00106\u001a\u000203J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u001fH\u0007J\u000e\u00109\u001a\u0002032\u0006\u00108\u001a\u00020\u001fJ\u000e\u0010:\u001a\u0002032\u0006\u00108\u001a\u00020\u001fJ\u000e\u0010;\u001a\u0002032\u0006\u00108\u001a\u00020\u001fJ\u000e\u0010<\u001a\u00020\f2\u0006\u00108\u001a\u00020\u001fJ\u0006\u0010=\u001a\u000203J\u0006\u0010>\u001a\u00020\u001fJ\u0018\u0010?\u001a\u0002032\u0006\u00108\u001a\u00020\u001f2\b\b\u0002\u0010@\u001a\u00020AJ\u000e\u0010B\u001a\u00020\f2\u0006\u00108\u001a\u00020\u001fJ\u0006\u0010C\u001a\u00020DJ\u000e\u0010E\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u001fJ\u0006\u0010G\u001a\u00020\u0015J\u0006\u0010H\u001a\u00020\u0015J\u0006\u0010I\u001a\u00020\u0015J\u0006\u0010J\u001a\u00020\u0015J\u0006\u0010K\u001a\u00020\u0015J\u0006\u0010L\u001a\u00020\fJ\u0010\u0010M\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000e8F¢\u0006\u0006\u001a\u0004\b!\u0010\u0010R\u0012\u0010\"\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b%\u0010&R&\u0010'\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006P"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroViewModel;", "Lcom/moneyfarm/MfViewModel;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "firebaseRemoteConfigUtil", "Lcom/moneyfarm/core/utils/FirebaseRemoteConfigUtil;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/utils/FirebaseRemoteConfigUtil;)V", "mShowNextLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "showNextLiveData", "Landroidx/lifecycle/LiveData;", "getShowNextLiveData", "()Landroidx/lifecycle/LiveData;", "mShowSignUpLiveData", "showSignUpLiveData", "getShowSignUpLiveData", "mSignUpLiveData", "", "signUpLiveData", "getSignUpLiveData", "mSignInLiveData", "signInLiveData", "getSignInLiveData", "mNextLiveData", "nextLiveData", "getNextLiveData", "mPageSelectedLiveData", "", "pageSelectedLiveData", "getPageSelectedLiveData", "mIncrease", "Ljava/lang/Boolean;", "increase", "getIncrease", "()Ljava/lang/Boolean;", "localizedContentPlatform", "Lcom/moneyfarm/data/enum/Platform;", "getLocalizedContentPlatform$annotations", "()V", "getLocalizedContentPlatform", "()Lcom/moneyfarm/data/enum/Platform;", "setLocalizedContentPlatform", "(Lcom/moneyfarm/data/enum/Platform;)V", "overallPages", "pages", "page1InnerPages", "signUpCtaLabelFirstPage", "", "signUpCtaLabelLastPage", "signInCtaLabelVerbose", "signInCtaLabel", "screenName", MessageType.PAGE, "title", "text", "moreContent", "hasMoreContent", "moreContentCta", "claimResource", "donutResourceName", "variant", "Lcom/moneyfarm/sections/intro/IntroViewModel$DonutVariant;", "trustPilotVisible", "getPlatformEntity", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "onPageSelected", "position", "onSignUp", "onSignIn", "onNext", "reset", "setupLocalizedContent", "updateLocalizedContent", "trackScreen", "Companion", "DonutVariant", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class IntroViewModel extends MfViewModel {
    public static final int OVERALL_PAGES = 6;
    public static final int PAGES = 2;
    public static final int PAGE_1_INNER_PAGES = 5;
    public static final int TRUST_PILOT_PAGE_IT = 3;
    public static final int TRUST_PILOT_PAGE_UK = 5;
    private final Datamanager dataManager;
    private final FirebaseRemoteConfigUtil firebaseRemoteConfigUtil;
    private Platform localizedContentPlatform;
    private Boolean mIncrease;
    private final MutableLiveData<Unit> mNextLiveData;
    private final MutableLiveData<Integer> mPageSelectedLiveData;
    private final MutableLiveData<Boolean> mShowNextLiveData;
    private final MutableLiveData<Boolean> mShowSignUpLiveData;
    private final MutableLiveData<Unit> mSignInLiveData;
    private final MutableLiveData<Unit> mSignUpLiveData;
    private final Trackers trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: IntroViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ void getLocalizedContentPlatform$annotations() {
    }

    public final int overallPages() {
        return 6;
    }

    public final int page1InnerPages() {
        return 5;
    }

    public final int pages() {
        return 2;
    }

    public IntroViewModel(Datamanager dataManager, Trackers trackers, FirebaseRemoteConfigUtil firebaseRemoteConfigUtil) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfigUtil, "firebaseRemoteConfigUtil");
        this.dataManager = dataManager;
        this.trackers = trackers;
        this.firebaseRemoteConfigUtil = firebaseRemoteConfigUtil;
        this.mShowNextLiveData = new MutableLiveData<>();
        this.mShowSignUpLiveData = new MutableLiveData<>();
        this.mSignUpLiveData = new MutableLiveData<>();
        this.mSignInLiveData = new MutableLiveData<>();
        this.mNextLiveData = new MutableLiveData<>();
        this.mPageSelectedLiveData = new MutableLiveData<>();
    }

    /* compiled from: IntroViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroViewModel$Companion;", "", "<init>", "()V", "OVERALL_PAGES", "", "getOVERALL_PAGES$annotations", "PAGES", "getPAGES$annotations", "PAGE_1_INNER_PAGES", "getPAGE_1_INNER_PAGES$annotations", "TRUST_PILOT_PAGE_UK", "getTRUST_PILOT_PAGE_UK$annotations", "TRUST_PILOT_PAGE_IT", "getTRUST_PILOT_PAGE_IT$annotations", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getOVERALL_PAGES$annotations() {
        }

        public static /* synthetic */ void getPAGES$annotations() {
        }

        public static /* synthetic */ void getPAGE_1_INNER_PAGES$annotations() {
        }

        public static /* synthetic */ void getTRUST_PILOT_PAGE_IT$annotations() {
        }

        public static /* synthetic */ void getTRUST_PILOT_PAGE_UK$annotations() {
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IntroViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroViewModel$DonutVariant;", "", "suffix", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSuffix", "()Ljava/lang/String;", Profile.DEFAULT_PROFILE_NAME, "Top", "Bottom", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DonutVariant {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DonutVariant[] $VALUES;
        private final String suffix;
        public static final DonutVariant Default = new DonutVariant(Profile.DEFAULT_PROFILE_NAME, 0, "");
        public static final DonutVariant Top = new DonutVariant("Top", 1, "_top");
        public static final DonutVariant Bottom = new DonutVariant("Bottom", 2, "_bottom");

        private static final /* synthetic */ DonutVariant[] $values() {
            return new DonutVariant[]{Default, Top, Bottom};
        }

        public static EnumEntries<DonutVariant> getEntries() {
            return $ENTRIES;
        }

        public static DonutVariant valueOf(String str) {
            return (DonutVariant) Enum.valueOf(DonutVariant.class, str);
        }

        public static DonutVariant[] values() {
            return (DonutVariant[]) $VALUES.clone();
        }

        private DonutVariant(String str, int i, String str2) {
            this.suffix = str2;
        }

        public final String getSuffix() {
            return this.suffix;
        }

        static {
            DonutVariant[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final LiveData<Boolean> getShowNextLiveData() {
        return this.mShowNextLiveData;
    }

    public final LiveData<Boolean> getShowSignUpLiveData() {
        return this.mShowSignUpLiveData;
    }

    public final LiveData<Unit> getSignUpLiveData() {
        return this.mSignUpLiveData;
    }

    public final LiveData<Unit> getSignInLiveData() {
        return this.mSignInLiveData;
    }

    public final LiveData<Unit> getNextLiveData() {
        return this.mNextLiveData;
    }

    public final LiveData<Integer> getPageSelectedLiveData() {
        return this.mPageSelectedLiveData;
    }

    /* renamed from: getIncrease, reason: from getter */
    public final Boolean getMIncrease() {
        return this.mIncrease;
    }

    public final Platform getLocalizedContentPlatform() {
        return this.localizedContentPlatform;
    }

    public final void setLocalizedContentPlatform(Platform platform) {
        this.localizedContentPlatform = platform;
    }

    public final String signUpCtaLabelFirstPage() {
        MfS.Companion companion = MfS.INSTANCE;
        String string = this.firebaseRemoteConfigUtil.getString("intro_page_0_cta_signUp");
        if (string == null) {
            string = MfSSmithersKey.INSTANCE.m14089getIntroPage0CtaSignUpJxLJQgU();
        }
        return companion.smithers(string, new MfSParam[0]);
    }

    public final String signUpCtaLabelLastPage() {
        MfS.Companion companion = MfS.INSTANCE;
        String string = this.firebaseRemoteConfigUtil.getString("intro_page_last_cta_signUp");
        if (string == null) {
            string = MfSSmithersKey.INSTANCE.m14090getIntroPageLastCtaSignUpJxLJQgU();
        }
        return companion.smithers(string, new MfSParam[0]);
    }

    public final String signInCtaLabelVerbose() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14088getIntroPage0CtaSignInVerboseJxLJQgU(), new MfSParam(MfSParam.Key.SignIn.INSTANCE, signInCtaLabel()));
    }

    public final String signInCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14087getIntroPage0CtaSignInJxLJQgU(), new MfSParam[0]);
    }

    public final String screenName(int page) {
        return MfS.INSTANCE.smithers("intro.page." + page + ".screenName", new MfSParam[0]);
    }

    public final String title(int page) {
        MfS.Companion companion = MfS.INSTANCE;
        String string = this.firebaseRemoteConfigUtil.getString("intro_page_" + page + "_title");
        if (string == null) {
            string = "intro.page." + page + ".title";
        }
        return companion.smithers(string, new MfSParam[0]);
    }

    public final String text(int page) {
        MfS.Companion companion = MfS.INSTANCE;
        String string = this.firebaseRemoteConfigUtil.getString("intro_page_" + page + "_text");
        if (string == null) {
            string = "intro.page." + page + ".text";
        }
        return companion.smithers(string, new MfSParam[0]);
    }

    public final String moreContent(int page) {
        return MfS.INSTANCE.smithers("intro.page." + page + ".moreContent", new MfSParam[0]);
    }

    public final boolean hasMoreContent(int page) {
        String moreContent = moreContent(page);
        StringBuilder sb = new StringBuilder("intro.page.");
        sb.append(page);
        sb.append(".moreContent");
        return (Intrinsics.areEqual(moreContent, sb.toString()) || StringsKt.isBlank(moreContent)) ? false : true;
    }

    public final String moreContentCta() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14091getIntroPageMoreContentCtaJxLJQgU(), new MfSParam[0]);
    }

    public final int claimResource() {
        Platform platform = this.localizedContentPlatform;
        int i = platform == null ? -1 : WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == -1) {
            return 0;
        }
        if (i == 1) {
            return R.drawable.ic_moneyfarm_logo_claim_it;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return R.drawable.ic_moneyfarm_logo_claim_gb;
    }

    public static /* synthetic */ String donutResourceName$default(IntroViewModel introViewModel, int i, DonutVariant donutVariant, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            donutVariant = DonutVariant.Default;
        }
        return introViewModel.donutResourceName(i, donutVariant);
    }

    public final String donutResourceName(int page, DonutVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        return "intro_donut_" + page + variant.getSuffix();
    }

    public final boolean trustPilotVisible(int page) {
        int i = WhenMappings.$EnumSwitchMapping$1[this.dataManager.getPlatformEntity().ordinal()];
        if (i == 1) {
            return page == 5;
        }
        if (i == 2) {
            return page == 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final PlatformEntity getPlatformEntity() {
        return this.dataManager.getPlatformEntity();
    }

    public final void onPageSelected(int position) {
        Boolean bool = true;
        if (position < overallPages() - 1) {
            this.mShowSignUpLiveData.setValue(false);
            this.mShowNextLiveData.setValue(bool);
        } else {
            this.mShowNextLiveData.setValue(false);
            this.mShowSignUpLiveData.setValue(bool);
        }
        trackScreen(position);
        Integer value = this.mPageSelectedLiveData.getValue();
        if (value != null && value.intValue() == position) {
            bool = null;
        } else if (value != null) {
            bool = Boolean.valueOf(value.intValue() < position);
        }
        this.mIncrease = bool;
        this.mPageSelectedLiveData.setValue(Integer.valueOf(position));
    }

    public final void onSignUp() {
        this.trackers.trackEvent(new TrackableEvent.IntroTryMoneyfarm());
        this.mSignUpLiveData.setValue(Unit.INSTANCE);
    }

    public final void onSignIn() {
        this.mSignInLiveData.setValue(Unit.INSTANCE);
    }

    public final void onNext() {
        this.mNextLiveData.setValue(Unit.INSTANCE);
    }

    public final void reset() {
        this.mPageSelectedLiveData.setValue(-1);
        this.mIncrease = null;
    }

    public final void setupLocalizedContent() {
        this.localizedContentPlatform = this.dataManager.getPlatform();
    }

    public final boolean updateLocalizedContent() {
        return this.localizedContentPlatform != this.dataManager.getPlatform();
    }

    private final void trackScreen(int position) {
        Trackers.trackScreen$default(this.trackers, TrackableScreen.Intro, String.valueOf(position + 1), screenName(position), null, 8, null);
    }
}
