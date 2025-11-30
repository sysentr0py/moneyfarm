package com.moneyfarm.sections.developeroptions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.Profile;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.ComposeShowkase;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.Platform;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsDesignSystemFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageLottieFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageSvgFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsLineChartMini;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsStoriesFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsUtilsFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBubbleFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemFaqListFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemFeatureListFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemHugeIconsFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoBarFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoBoxSectionComponentFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoSmallCardFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMarkdownAssetsFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMarkdownFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMfChipGroupFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemPageFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemProgressFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSegmentFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSelectionOptionFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStorySliderFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTabViewFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTableFragment;
import com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTagFragment;
import com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsBandyerParamsFragment;
import com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsFcmTokenFragment;
import com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsGuestIDFragment;
import com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsSharedPrefsFragment;
import com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyActivity;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyType;
import com.moneyfarm.sections.html.HtmlActivity;
import com.moneyfarm.sections.lockingupdate.LockingUpdateActivity;
import com.moneyfarm.sections.packages.PackagesActivity;
import com.moneyfarm.showcase.WizardShowcaseActivity;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.ui.SelectionBaseView;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeveloperOptionsActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0003\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\r\u0010\b\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\t¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "Companion", "Mode", "DeveloperOptionsFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DeveloperOptionsActivity extends MfAbsUnsignedActivity {
    private static final String PARAM_MODE = "PARAM_MODE";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: DeveloperOptionsActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.ChartsViewer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.LineChartMini.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Mode.DesignSystem.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Mode.LottieViewer.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Mode.RequiredActions.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Mode.ScrollableBanners.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Mode.Stories.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Mode.SvgViewer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Mode.Utils.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Mode.BandyerParams.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Mode.FcmToken.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Mode.GuestID.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Mode.SharedPreferences.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Mode.WizardSettings.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Mode.DesignSystemAlert.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Mode.DesignSystemBorderedList.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Mode.DesignSystemBubble.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[Mode.DesignSystemMfChipGroup.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[Mode.DesignSystemDetailedCard.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[Mode.DesignSystemFaqList.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[Mode.DesignSystemFeatureList.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[Mode.DesignSystemPage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[Mode.DesignSystemProgress.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[Mode.DesignSystemInfoBar.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[Mode.DesignSystemInfoBox.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[Mode.DesignSystemInfoSmallCard.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[Mode.DesignSystemMarkdown.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[Mode.DesignSystemMarkdownAssets.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[Mode.DesignSystemMediumCard.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[Mode.DesignSystemMiniCard.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[Mode.DesignSystemSegment.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[Mode.DesignSystemSelectionOption.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[Mode.DesignSystemStickyCTAs.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[Mode.DesignSystemStorySlider.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[Mode.DesignSystemTable.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[Mode.DesignSystemTabView.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[Mode.DesignSystemTag.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[Mode.DesignSystemHugeIcons.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[Mode.ChartsViewerDetail.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[Mode.LottieViewerDetail.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[Mode.SvgViewerDetail.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: DeveloperOptionsActivity.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010JA\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0019\"\u00020\t¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Companion;", "", "<init>", "()V", DeveloperOptionsActivity.PARAM_MODE, "", "setup", "", "view", "Landroid/view/View;", "launch", "context", "Landroid/content/Context;", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", Message.JsonKeys.PARAMS, "Landroid/os/Bundle;", "setupView", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "content", "", "(Landroidx/fragment/app/Fragment;Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;Landroid/view/LayoutInflater;Landroid/view/ViewGroup;[Landroid/view/View;)Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setup(View view) {
            if (view != null && DevelopmentToolsKt.developerOptionsEnabled()) {
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Companion$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        boolean z;
                        z = DeveloperOptionsActivity.Companion.setup$lambda$0(view2);
                        return z;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setup$lambda$0(View view) {
            launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), Mode.Default, null, 4, null);
            return true;
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, Mode mode, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            companion.launch(context, mode, bundle);
        }

        public final void launch(Context context, Mode mode, Bundle params) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intent putExtra = new Intent(context, (Class<?>) DeveloperOptionsActivity.class).putExtra(DeveloperOptionsActivity.PARAM_MODE, mode.ordinal());
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            if (params != null) {
                putExtra.putExtras(params);
            }
            if (context != null) {
                context.startActivity(putExtra);
            }
        }

        public final View setupView(Fragment fragment, Mode mode, LayoutInflater inflater, ViewGroup container, View... content) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(content, "content");
            View inflate = inflater.inflate(R.layout.screen_developer_options, container, false);
            ViewGroup viewGroup = inflate instanceof ViewGroup ? (ViewGroup) inflate : null;
            if (viewGroup != null) {
                MfAbsFragment.INSTANCE.setupToolbar(fragment, (Toolbar) viewGroup.findViewById(R.id.toolbar), mode.getTitle(), true);
                for (View view : content) {
                    viewGroup.addView(view);
                }
            }
            Intrinsics.checkNotNull(inflate);
            return inflate;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DeveloperOptionsActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b=\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bD¨\u0006E"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "", "title", "", "text", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "visibleInHome", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;Z)V", "getTitle", "()Ljava/lang/String;", "getText", "getListener", "()Landroid/view/View$OnClickListener;", "getVisibleInHome", "()Z", Profile.DEFAULT_PROFILE_NAME, "Packages", "ChartsViewer", "LineChartMini", "DesignSystem", "DesignSystemCompose", "GuidedJourneyExplore", "InternalBrowser", "LockingUpdateAllowed", "LockingUpdateNotAllowed", "LottieViewer", "MfaAuthorizationRequest", "RequiredActions", "ScrollableBanners", "Stories", "SvgViewer", "Utils", "WizardShowcase", "BandyerParams", "FcmToken", "GuestID", "OpenAuthenticatedWebView", "SharedPreferences", "WizardSettings", "DesignSystemAlert", "DesignSystemBorderedList", "DesignSystemBubble", "DesignSystemMfChipGroup", "DesignSystemDetailedCard", "DesignSystemFaqList", "DesignSystemFeatureList", "DesignSystemInfoBar", "DesignSystemInfoBox", "DesignSystemInfoSmallCard", "DesignSystemMarkdown", "DesignSystemMarkdownAssets", "DesignSystemMediumCard", "DesignSystemMiniCard", "DesignSystemPage", "DesignSystemProgress", "DesignSystemSegment", "DesignSystemSelectionOption", "DesignSystemStickyCTAs", "DesignSystemStorySlider", "DesignSystemTable", "DesignSystemTabView", "DesignSystemTag", "DesignSystemHugeIcons", "ChartsViewerDetail", "LottieViewerDetail", "SvgViewerDetail", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        private final View.OnClickListener listener;
        private final String text;
        private final String title;
        private final boolean visibleInHome;
        public static final Mode Default = new Mode(Profile.DEFAULT_PROFILE_NAME, 0, "Developers Tools", null, null, false);
        public static final Mode Packages = new Mode("Packages", 1, "Packages", "### Packages\n\nOpens the Packages section regardless of FFs", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$0(view);
            }
        }, false, 8, null);
        public static final Mode ChartsViewer = new Mode("ChartsViewer", 2, "Charts Viewer", "### Charts Viewer\n\nTest portfolio detail charts", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$1(view);
            }
        }, false, 8, null);
        public static final Mode LineChartMini = new Mode("LineChartMini", 3, "LineChartMini Viewer", "### LineChartMini Viewer\n\n(Temporary) Test LineChartMini charts", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$2(view);
            }
        }, false, 8, null);
        public static final Mode DesignSystem = new Mode("DesignSystem", 4, "Design System", "### Design System\n\nDesign System components showcase", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$3(view);
            }
        }, false, 8, null);
        public static final Mode DesignSystemCompose = new Mode("DesignSystemCompose", 5, "Design System", "### Design System Compose\n\nDesign System components showcase", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$4(view);
            }
        }, false, 8, null);
        public static final Mode GuidedJourneyExplore = new Mode("GuidedJourneyExplore", 6, "GuidedJourney Explore", "### GuidedJourneyExplore", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$5(view);
            }
        }, false, 8, null);
        public static final Mode InternalBrowser = new Mode("InternalBrowser", 7, "Internal Browser", "### InternalBrowser", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda37
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$6(view);
            }
        }, false, 8, null);
        public static final Mode LockingUpdateAllowed = new Mode("LockingUpdateAllowed", 8, "Locking Update Allowed", "### Locking Update\n\nUpdate allowed", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$7(view);
            }
        }, false, 8, null);
        public static final Mode LockingUpdateNotAllowed = new Mode("LockingUpdateNotAllowed", 9, "Locking Update Not Allowed", "### Locking Update\n\nUpdate not allowed", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda39
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$8(view);
            }
        }, false, 8, null);
        public static final Mode LottieViewer = new Mode("LottieViewer", 10, "Lottie Viewer", "### Lottie Viewer\n\nTest Lottie animations uploaded on Firebase", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$9(view);
            }
        }, false, 8, null);
        public static final Mode MfaAuthorizationRequest = new Mode("MfaAuthorizationRequest", 11, "MfaAuthorizationRequest", "### MfaAuthorizationRequest\n\nSimulate MFA Authorization Request from another device", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$10(view);
            }
        }, false, 8, null);
        public static final Mode RequiredActions = new Mode("RequiredActions", 12, "RequiredActions", "### Required actions\n\nTest all the existing required actions", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$11(view);
            }
        }, false, 8, null);
        public static final Mode ScrollableBanners = new Mode("ScrollableBanners", 13, "ScrollableBanners", "### Test scrollable banners\n\nTo handle the card click and open the related story you need to be logged in", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$12(view);
            }
        }, false, 8, null);
        public static final Mode Stories = new Mode("Stories", 14, "Stories", "### Test Stories\n\nVisualise stories", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$13(view);
            }
        }, false, 8, null);
        public static final Mode SvgViewer = new Mode("SvgViewer", 15, "SVG Viewer", "### SVG Viewer\n\nTest SVG uploaded on Firebase", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$14(view);
            }
        }, false, 8, null);
        public static final Mode Utils = new Mode("Utils", 16, "Utils", "### Utils\n\nUseful stuff for devs", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$15(view);
            }
        }, false, 8, null);
        public static final Mode WizardShowcase = new Mode("WizardShowcase", 17, "Wizard Showcase", "### Wizard Showcase\n\nWizard component list", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda44
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$16(view);
            }
        }, false, 8, null);
        public static final Mode BandyerParams = new Mode("BandyerParams", 18, "Bandyer params", "### Bandyer params\n\nCurrent *bandyerId* and *accessToken*", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$17(view);
            }
        }, false);
        public static final Mode FcmToken = new Mode("FcmToken", 19, "FCM token", "### FCM token\n\nCurrent FCM token", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda46
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$18(view);
            }
        }, false);
        public static final Mode GuestID = new Mode("GuestID", 20, "GuestID", "### Guest ID\n\nCurrent GuestID (or AnonymousID)", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$19(view);
            }
        }, false);
        public static final Mode OpenAuthenticatedWebView = new Mode("OpenAuthenticatedWebView", 21, "Open Authenticated WebView", "### Open Authenticated WebView\n\nOpen WebView using the current Access token\n(NEEDS STAGE VPN TO BE ENABLED)", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$20(view);
            }
        }, false);
        public static final Mode SharedPreferences = new Mode("SharedPreferences", 22, "Shared Preferences", "### SharedPreferences\n\nRemove the selected shared preference", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$21(view);
            }
        }, false);
        public static final Mode WizardSettings = new Mode("WizardSettings", 23, "Wizard Settings", "### Wizard Settings\n\nSetup *Wizard* for debug", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$22(view);
            }
        }, false);
        public static final Mode DesignSystemAlert = new Mode("DesignSystemAlert", 24, "Alert", "### Alert", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$23(view);
            }
        }, false);
        public static final Mode DesignSystemBorderedList = new Mode("DesignSystemBorderedList", 25, "BorderedList", "### BorderedList", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$24(view);
            }
        }, false);
        public static final Mode DesignSystemBubble = new Mode("DesignSystemBubble", 26, "Bubble", "### Bubble", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$25(view);
            }
        }, false);
        public static final Mode DesignSystemMfChipGroup = new Mode("DesignSystemMfChipGroup", 27, "Chip group", "### Chip group", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$26(view);
            }
        }, false);
        public static final Mode DesignSystemDetailedCard = new Mode("DesignSystemDetailedCard", 28, "Detailed Card", "### Detailed Card", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$27(view);
            }
        }, false);
        public static final Mode DesignSystemFaqList = new Mode("DesignSystemFaqList", 29, "Faq list", "### Faq list", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$28(view);
            }
        }, false);
        public static final Mode DesignSystemFeatureList = new Mode("DesignSystemFeatureList", 30, "Feature list", "### Feature list", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$29(view);
            }
        }, false);
        public static final Mode DesignSystemInfoBar = new Mode("DesignSystemInfoBar", 31, "Info Bar", "### InfoBar", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$30(view);
            }
        }, false);
        public static final Mode DesignSystemInfoBox = new Mode("DesignSystemInfoBox", 32, "Info Box", "### InfoBox", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$31(view);
            }
        }, false);
        public static final Mode DesignSystemInfoSmallCard = new Mode("DesignSystemInfoSmallCard", 33, "Info Small Card", "### Info Small Card", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$32(view);
            }
        }, false);
        public static final Mode DesignSystemMarkdown = new Mode("DesignSystemMarkdown", 34, "Markdown", "### Markdown\n\nSmithers copy: _\"markdown.test\"_", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$33(view);
            }
        }, false);
        public static final Mode DesignSystemMarkdownAssets = new Mode("DesignSystemMarkdownAssets", 35, "Markdown assets", "### Markdown assets\n\nUsed to test the dark mode support on markdown assets", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$34(view);
            }
        }, false);
        public static final Mode DesignSystemMediumCard = new Mode("DesignSystemMediumCard", 36, "Medium Card", "### Medium Card", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$35(view);
            }
        }, false);
        public static final Mode DesignSystemMiniCard = new Mode("DesignSystemMiniCard", 37, "Mini Card", "### Mini Card", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$36(view);
            }
        }, false);
        public static final Mode DesignSystemPage = new Mode("DesignSystemPage", 38, "Page", "### Page component", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$37(view);
            }
        }, false);
        public static final Mode DesignSystemProgress = new Mode("DesignSystemProgress", 39, "Progress", "### Progress", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$38(view);
            }
        }, false);
        public static final Mode DesignSystemSegment = new Mode("DesignSystemSegment", 40, "Segment", "### Segment", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$39(view);
            }
        }, false);
        public static final Mode DesignSystemSelectionOption = new Mode("DesignSystemSelectionOption", 41, "SelectionOption", "### SelectionOption", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$40(view);
            }
        }, false);
        public static final Mode DesignSystemStickyCTAs = new Mode("DesignSystemStickyCTAs", 42, "StickyCTAs", "### StickyCTAs", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$41(view);
            }
        }, false);
        public static final Mode DesignSystemStorySlider = new Mode("DesignSystemStorySlider", 43, "StorySlider", "### StorySlider", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$42(view);
            }
        }, false);
        public static final Mode DesignSystemTable = new Mode("DesignSystemTable", 44, "Table", "### Table", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$43(view);
            }
        }, false);
        public static final Mode DesignSystemTabView = new Mode("DesignSystemTabView", 45, "TabView", "### TabView", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$44(view);
            }
        }, false);
        public static final Mode DesignSystemTag = new Mode("DesignSystemTag", 46, "Tags", "### Tags", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$45(view);
            }
        }, false);
        public static final Mode DesignSystemHugeIcons = new Mode("DesignSystemHugeIcons", 47, "HugeIcons", "### HugeIcons", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$Mode$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperOptionsActivity.Mode._init_$lambda$46(view);
            }
        }, false);
        public static final Mode ChartsViewerDetail = new Mode("ChartsViewerDetail", 48, "Charts Viewer", null, null, false);
        public static final Mode LottieViewerDetail = new Mode("LottieViewerDetail", 49, "Lottie Viewer", null, null, false);
        public static final Mode SvgViewerDetail = new Mode("SvgViewerDetail", 50, "SVG Viewer", null, null, false);

        /* compiled from: DeveloperOptionsActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
            }
        }

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{Default, Packages, ChartsViewer, LineChartMini, DesignSystem, DesignSystemCompose, GuidedJourneyExplore, InternalBrowser, LockingUpdateAllowed, LockingUpdateNotAllowed, LottieViewer, MfaAuthorizationRequest, RequiredActions, ScrollableBanners, Stories, SvgViewer, Utils, WizardShowcase, BandyerParams, FcmToken, GuestID, OpenAuthenticatedWebView, SharedPreferences, WizardSettings, DesignSystemAlert, DesignSystemBorderedList, DesignSystemBubble, DesignSystemMfChipGroup, DesignSystemDetailedCard, DesignSystemFaqList, DesignSystemFeatureList, DesignSystemInfoBar, DesignSystemInfoBox, DesignSystemInfoSmallCard, DesignSystemMarkdown, DesignSystemMarkdownAssets, DesignSystemMediumCard, DesignSystemMiniCard, DesignSystemPage, DesignSystemProgress, DesignSystemSegment, DesignSystemSelectionOption, DesignSystemStickyCTAs, DesignSystemStorySlider, DesignSystemTable, DesignSystemTabView, DesignSystemTag, DesignSystemHugeIcons, ChartsViewerDetail, LottieViewerDetail, SvgViewerDetail};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$10(View view) {
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        private Mode(String str, int i, String str2, String str3, View.OnClickListener onClickListener, boolean z) {
            this.title = str2;
            this.text = str3;
            this.listener = onClickListener;
            this.visibleInHome = z;
        }

        /* synthetic */ Mode(String str, int i, String str2, String str3, View.OnClickListener onClickListener, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, str3, onClickListener, (i2 & 8) != 0 ? true : z);
        }

        public final View.OnClickListener getListener() {
            return this.listener;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getVisibleInHome() {
            return this.visibleInHome;
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(View view) {
            PackagesActivity.INSTANCE.launch(view.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), ChartsViewer, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$2(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), LineChartMini, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$3(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystem, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$4(View view) {
            ComposeShowkase composeShowkase = ComposeShowkase.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            composeShowkase.launch(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$5(View view) {
            PlatformEntity platformEntity;
            GuidedJourneyActivity.Companion companion = GuidedJourneyActivity.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i = WhenMappings.$EnumSwitchMapping$0[I18n.INSTANCE.getPlatformData().getPlatform().ordinal()];
            if (i == 1) {
                platformEntity = PlatformEntity.IT;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                platformEntity = PlatformEntity.GB;
            }
            companion.launch(context, new GuidedJourneyType.Explore(platformEntity));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$6(View view) {
            HtmlActivity.Companion.launch$default(HtmlActivity.INSTANCE, view.getContext(), null, "https://www.google.com/", null, null, false, 58, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$7(View view) {
            LockingUpdateActivity.INSTANCE.launch(view.getContext(), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$8(View view) {
            LockingUpdateActivity.INSTANCE.launch(view.getContext(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$9(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), LottieViewer, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$11(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), RequiredActions, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$12(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), ScrollableBanners, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$13(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), Stories, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$14(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), SvgViewer, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$15(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), Utils, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$16(View view) {
            view.getContext().startActivity(new Intent(view.getContext(), (Class<?>) WizardShowcaseActivity.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$17(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), BandyerParams, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$18(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), FcmToken, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$19(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), GuestID, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$20(View view) {
            HtmlActivity.Companion.launch$default(HtmlActivity.INSTANCE, view.getContext(), null, "https://app-test.moneyfarm.com/", null, null, true, 26, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$21(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), SharedPreferences, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$22(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), WizardSettings, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$23(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemAlert, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$24(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemBorderedList, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$25(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemBubble, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$26(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemMfChipGroup, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$27(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemDetailedCard, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$28(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemFaqList, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$29(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemFeatureList, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$30(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemInfoBar, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$31(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemInfoBox, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$32(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemInfoSmallCard, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$33(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemMarkdown, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$34(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemMarkdownAssets, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$35(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemMediumCard, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$36(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemMiniCard, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$37(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemPage, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$38(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemProgress, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$39(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemSegment, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$40(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemSelectionOption, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$41(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemStickyCTAs, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$42(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemStorySlider, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$43(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemTable, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$44(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemTabView, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$45(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemTag, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$46(View view) {
            Companion.launch$default(DeveloperOptionsActivity.INSTANCE, view.getContext(), DesignSystemHugeIcons, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        create$app_playStoreRelease();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        DeveloperOptionsFragment developerOptionsFragment;
        Mode mode = (Mode) Mode.getEntries().get(getIntent().getIntExtra(PARAM_MODE, Mode.Default.ordinal()));
        switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
            case 1:
                developerOptionsFragment = new DeveloperOptionsFragment();
                break;
            case 2:
                developerOptionsFragment = new DevOptsFirebaseStorageListFragment(DevOptsFirebaseStorageListFragment.Mode.Charts);
                break;
            case 3:
                developerOptionsFragment = new DevOptsLineChartMini();
                break;
            case 4:
                developerOptionsFragment = new DevOptsDesignSystemFragment();
                break;
            case 5:
                developerOptionsFragment = new DevOptsFirebaseStorageListFragment(DevOptsFirebaseStorageListFragment.Mode.Lottie);
                break;
            case 6:
                developerOptionsFragment = new DevOptsRequiredActionsFragment();
                break;
            case 7:
                developerOptionsFragment = new DevOptsScrollableBannersFragment();
                break;
            case 8:
                developerOptionsFragment = new DevOptsStoriesFragment();
                break;
            case 9:
                developerOptionsFragment = new DevOptsFirebaseStorageListFragment(DevOptsFirebaseStorageListFragment.Mode.Svg);
                break;
            case 10:
                developerOptionsFragment = new DevOptsUtilsFragment();
                break;
            case 11:
                developerOptionsFragment = new DevOptsUtilsBandyerParamsFragment();
                break;
            case 12:
                developerOptionsFragment = new DevOptsUtilsFcmTokenFragment();
                break;
            case 13:
                developerOptionsFragment = new DevOptsUtilsGuestIDFragment();
                break;
            case 14:
                developerOptionsFragment = new DevOptsUtilsSharedPrefsFragment();
                break;
            case 15:
                developerOptionsFragment = new DevOptsUtilsWizardSettingsFragment();
                break;
            case 16:
                developerOptionsFragment = new DevOptsDesignSystemAlertFragment();
                break;
            case 17:
                developerOptionsFragment = new DevOptsDesignSystemBorderedListFragment();
                break;
            case 18:
                developerOptionsFragment = new DevOptsDesignSystemBubbleFragment();
                break;
            case 19:
                developerOptionsFragment = new DevOptsDesignSystemMfChipGroupFragment();
                break;
            case 20:
                developerOptionsFragment = new DevOptsDesignSystemDetailedCardFragment();
                break;
            case 21:
                developerOptionsFragment = new DevOptsDesignSystemFaqListFragment();
                break;
            case 22:
                developerOptionsFragment = new DevOptsDesignSystemFeatureListFragment();
                break;
            case 23:
                developerOptionsFragment = new DevOptsDesignSystemPageFragment();
                break;
            case 24:
                developerOptionsFragment = new DevOptsDesignSystemProgressFragment();
                break;
            case 25:
                developerOptionsFragment = new DevOptsDesignSystemInfoBarFragment();
                break;
            case 26:
                developerOptionsFragment = new DevOptsDesignSystemInfoBoxSectionComponentFragment();
                break;
            case 27:
                developerOptionsFragment = new DevOptsDesignSystemInfoSmallCardFragment();
                break;
            case 28:
                developerOptionsFragment = new DevOptsDesignSystemMarkdownFragment();
                break;
            case 29:
                developerOptionsFragment = new DevOptsDesignSystemMarkdownAssetsFragment();
                break;
            case 30:
                developerOptionsFragment = new DevOptsDesignSystemMediumCardFragment();
                break;
            case 31:
                developerOptionsFragment = new DevOptsDesignSystemMiniCardFragment();
                break;
            case 32:
                developerOptionsFragment = new DevOptsDesignSystemSegmentFragment();
                break;
            case 33:
                developerOptionsFragment = new DevOptsDesignSystemSelectionOptionFragment();
                break;
            case 34:
                developerOptionsFragment = new DevOptsDesignSystemStickyCtas();
                break;
            case 35:
                developerOptionsFragment = new DevOptsDesignSystemStorySliderFragment();
                break;
            case 36:
                developerOptionsFragment = new DevOptsDesignSystemTableFragment();
                break;
            case 37:
                developerOptionsFragment = new DevOptsDesignSystemTabViewFragment();
                break;
            case 38:
                developerOptionsFragment = new DevOptsDesignSystemTagFragment();
                break;
            case 39:
                developerOptionsFragment = new DevOptsDesignSystemHugeIconsFragment();
                break;
            case 40:
                developerOptionsFragment = new DevOptsFirebaseStorageChartFragment();
                break;
            case 41:
                developerOptionsFragment = new DevOptsFirebaseStorageLottieFragment();
                break;
            case 42:
                developerOptionsFragment = new DevOptsFirebaseStorageSvgFragment();
                break;
            default:
                throw new IllegalArgumentException("Mode " + mode + " has not an associated fragment. Check your code!");
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, developerOptionsFragment).commitAllowingStateLoss();
    }

    /* compiled from: DeveloperOptionsActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$DeveloperOptionsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "ViewHolderItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DeveloperOptionsFragment extends Fragment {
        public static final int $stable = 8;

        /* compiled from: DeveloperOptionsActivity.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$DeveloperOptionsFragment$ViewHolderItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "setItem", "", "item", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ViewHolderItem extends RecyclerView.ViewHolder {
            public static final int $stable = 8;
            private final Fragment fragment;

            /* compiled from: DeveloperOptionsActivity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Mode.values().length];
                    try {
                        iArr[Mode.MfaAuthorizationRequest.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public final Fragment getFragment() {
                return this.fragment;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public ViewHolderItem(Fragment fragment) {
                super(r1);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Context requireContext = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                SelectionBaseView selectionBaseView = new SelectionBaseView(requireContext, null, 0, 6, null);
                Context context = selectionBaseView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                MarkdownView markdownView = new MarkdownView(context, null, 2, null);
                isNotAttached.setupPadding(markdownView, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
                selectionBaseView.setContent(markdownView);
                this.fragment = fragment;
                View view = this.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
                View findViewById = this.itemView.findViewById(R.id.ui_component_selection_view_container);
                if (findViewById != null) {
                    isNotAttached.setupPadding(findViewById, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0));
                }
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                isNotAttached.setupMargins(itemView2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
            }

            public final void setItem(Mode item) {
                View.OnClickListener listener;
                Intrinsics.checkNotNullParameter(item, "item");
                View view = this.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
                View content = ((SelectionBaseView) view).getContent();
                Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.moneyfarm.ds.components.MarkdownView");
                MarkdownView.setText$default((MarkdownView) content, item.getText(), null, null, 6, null);
                View view2 = this.itemView;
                if (WhenMappings.$EnumSwitchMapping$0[item.ordinal()] == 1) {
                    listener = new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$DeveloperOptionsFragment$ViewHolderItem$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            DeveloperOptionsActivity.DeveloperOptionsFragment.ViewHolderItem.setItem$lambda$3(DeveloperOptionsActivity.DeveloperOptionsFragment.ViewHolderItem.this, view3);
                        }
                    };
                } else {
                    listener = item.getListener();
                }
                view2.setOnClickListener(listener);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void setItem$lambda$3(ViewHolderItem viewHolderItem, View view) {
                DeveloperOptionsUtils.INSTANCE.showMfaAuthorizationRequest(viewHolderItem.fragment);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            if (container == null) {
                return null;
            }
            Mode mode = Mode.Default;
            RecyclerView recyclerView = new RecyclerView(container.getContext());
            isNotAttached.setupPadding(recyclerView, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12));
            recyclerView.setClipToPadding(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity$DeveloperOptionsFragment$onCreateView$1$1
                private final List<DeveloperOptionsActivity.Mode> mItems;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    EnumEntries<DeveloperOptionsActivity.Mode> entries = DeveloperOptionsActivity.Mode.getEntries();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : entries) {
                        if (((DeveloperOptionsActivity.Mode) obj).getVisibleInHome()) {
                            arrayList.add(obj);
                        }
                    }
                    this.mItems = arrayList;
                }

                public final List<DeveloperOptionsActivity.Mode> getMItems() {
                    return this.mItems;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new DeveloperOptionsActivity.DeveloperOptionsFragment.ViewHolderItem(DeveloperOptionsActivity.DeveloperOptionsFragment.this);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    ((DeveloperOptionsActivity.DeveloperOptionsFragment.ViewHolderItem) holder).setItem(this.mItems.get(position));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount */
                public int getGlobalSize() {
                    return this.mItems.size();
                }
            });
            Unit unit = Unit.INSTANCE;
            return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, recyclerView);
        }
    }
}
