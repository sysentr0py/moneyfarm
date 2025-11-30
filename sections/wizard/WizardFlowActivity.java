package com.moneyfarm.sections.wizard;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.databinding.WizardProgressBarBinding;
import com.moneyfarm.databinding.WizardProgressBarItemBinding;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.pages.AbsPage;
import com.moneyfarm.ui.BottomSheetWrapContentContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.OnBoardingContent;
import com.moneyfarm.ui.OnBoardingContentItem;
import com.rudderstack.android.sdk.core.MessageType;
import defpackage.isNotAttached;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryThread;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: WizardFlowActivity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardFlowActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "WizardFlowFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardFlowActivity extends MfAbsPinActivity {
    public static final String PARAM_HTML_CONTRACT = "PARAM_HTML_CONTRACT";
    public static final String PARAM_MANAGER = "PARAM_MANAGER";
    public static final String PARAM_ON_LOAD = "PARAM_ON_LOAD";
    public static final String PARAM_QUERY_PARAMS = "PARAM_QUERY_PARAMS";
    public static final String PARAM_START_FROM_STEP = "PARAM_START_FROM_STEP";
    public static final String PARAM_WIZARD = "PARAM_WIZARD";
    private AbsPagerWrapperFragment fragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: WizardFlowActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102*\u0010\u0011\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00130\u0012\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardFlowActivity$Companion;", "", "<init>", "()V", WizardFlowActivity.PARAM_MANAGER, "", WizardFlowActivity.PARAM_ON_LOAD, WizardFlowActivity.PARAM_HTML_CONTRACT, WizardFlowActivity.PARAM_WIZARD, WizardFlowActivity.PARAM_START_FROM_STEP, WizardFlowActivity.PARAM_QUERY_PARAMS, "launch", "", "context", "Landroid/content/Context;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "(Landroid/content/Context;Lcom/moneyfarm/data/legacy/Wizard$Type;[Lkotlin/Pair;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void launch(Context context, Wizard.Type wizard, Pair<String, String>... params) {
            Intrinsics.checkNotNullParameter(wizard, "wizard");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) WizardFlowActivity.class);
            intent.putExtra(WizardFlowActivity.PARAM_WIZARD, wizard.getKey());
            intent.putExtra(WizardFlowActivity.PARAM_QUERY_PARAMS, (Serializable) params);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Wizard.Type type;
        Object obj;
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(PARAM_WIZARD);
        Wizard.Type[] values = Wizard.Type.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                type = null;
                break;
            }
            type = values[i];
            Wizard.Type type2 = type;
            if (stringExtra != null && StringsKt.equals(stringExtra, type2.getKey(), true)) {
                break;
            } else {
                i++;
            }
        }
        Wizard.Type type3 = type;
        if (type3 == null) {
            finish();
            return;
        }
        WizardFlowFragment.Companion companion = WizardFlowFragment.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PARAM_QUERY_PARAMS, Pair[].class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PARAM_QUERY_PARAMS);
            if (!(serializableExtra instanceof Pair[])) {
                serializableExtra = null;
            }
            obj = (Serializable) ((Pair[]) serializableExtra);
        }
        Pair<String, String>[] pairArr = obj instanceof Pair[] ? (Pair[]) obj : null;
        if (pairArr == null) {
            pairArr = new Pair[0];
        }
        this.fragment = companion.newInstance(type3, pairArr);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i2 = R.id.mainContent;
        AbsPagerWrapperFragment absPagerWrapperFragment = this.fragment;
        Intrinsics.checkNotNull(absPagerWrapperFragment);
        beginTransaction.replace(i2, absPagerWrapperFragment).commitAllowingStateLoss();
    }

    /* compiled from: WizardFlowActivity.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u000bJ\b\u0010\u001c\u001a\u00020\u000bH\u0016J\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eJ\b\u0010 \u001a\u00020\u000bH\u0002J\u000e\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#J \u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u001f2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J\u0012\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020#H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/WizardProgressBarBinding;", "mContactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "getBtnsContainer", "Landroid/view/ViewGroup;", "setupPages", "clearPages", "setPage", MessageType.PAGE, "Lcom/moneyfarm/sections/wizard/pages/AbsPage$Page;", "removeLastPage", "onFinished", "getQueryParams", "", "", "resetProgress", "setProgressVisibility", "visible", "", "setProgress", "title", SentryThread.JsonKeys.CURRENT, "", "max", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "setupToolbarNavigationIcon", "showClose", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static class WizardFlowFragment extends AbsPagerWrapperFragment {
        private WizardProgressBarBinding binding;
        private final ContactUsBottomSheet mContactUsBottomSheet = new ContactUsBottomSheet(null, 1, 0 == true ? 1 : 0);

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: WizardFlowActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Wizard.Type.values().length];
                try {
                    iArr[Wizard.Type.OnBoarding.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Wizard.Type.AddBankAccount.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Wizard.Type.AddFunds.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Wizard.Type.CreateSipp.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Wizard.Type.Disinvestment.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Wizard.Type.InitialFunding.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Wizard.Type.JisaBeneficiaryUpdate.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Wizard.Type.PersonalDetailsUpdate.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Wizard.Type.PIP.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Wizard.Type.PortfolioCreation.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Wizard.Type.ShareInvesting.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Wizard.Type.TransferJISA.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Wizard.Type.TransferSipp.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[Wizard.Type.PensionMiniJourney.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[Wizard.Type.Withdrawal.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[Wizard.Type.IdentificationDocumentUpdate.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* compiled from: WizardFlowActivity.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001a\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "(Lcom/moneyfarm/data/legacy/Wizard$Type;[Lkotlin/Pair;)Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final WizardFlowFragment newInstance(Wizard.Type wizard, Pair<String, String>[] params) {
                Intrinsics.checkNotNullParameter(wizard, "wizard");
                Intrinsics.checkNotNullParameter(params, "params");
                Bundle bundle = new Bundle();
                bundle.putString(WizardFlowActivity.PARAM_WIZARD, wizard.getKey());
                bundle.putSerializable(WizardFlowActivity.PARAM_QUERY_PARAMS, (Serializable) params);
                WizardFlowFragment wizardFlowFragment = new WizardFlowFragment();
                wizardFlowFragment.setArguments(bundle);
                return wizardFlowFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public void onAttach(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.onAttach(context);
            final OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
            OnBackPressedDispatcherKt.addCallback(onBackPressedDispatcher, this, true, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardFlowActivity$WizardFlowFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onAttach$lambda$10;
                    onAttach$lambda$10 = WizardFlowActivity.WizardFlowFragment.onAttach$lambda$10(WizardFlowActivity.WizardFlowFragment.this, context, onBackPressedDispatcher, (OnBackPressedCallback) obj);
                    return onAttach$lambda$10;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onAttach$lambda$10(final WizardFlowFragment wizardFlowFragment, Context context, OnBackPressedDispatcher onBackPressedDispatcher, OnBackPressedCallback addCallback) {
            Wizard.Type type;
            List<WizardBreadcrumb> breadcrumbs;
            OnBoardingContentItem.Style style;
            Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
            if (wizardFlowFragment.canGoBack()) {
                return Unit.INSTANCE;
            }
            Bundle arguments = wizardFlowFragment.getArguments();
            View view = null;
            String string = arguments != null ? arguments.getString(WizardFlowActivity.PARAM_WIZARD) : null;
            Wizard.Type[] values = Wizard.Type.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    type = null;
                    break;
                }
                type = values[i];
                Wizard.Type type2 = type;
                if (string != null && StringsKt.equals(string, type2.getKey(), true)) {
                    break;
                }
                i++;
            }
            Wizard.Type type3 = type;
            if (type3 == null) {
                addCallback.setEnabled(false);
                onBackPressedDispatcher.onBackPressed();
                return Unit.INSTANCE;
            }
            String key = type3.getKey();
            if (WhenMappings.$EnumSwitchMapping$0[type3.ordinal()] == 1) {
                Object obj = wizardFlowFragment.getParams().get(WizardFlowActivity.PARAM_MANAGER);
                WizardManager wizardManager = obj instanceof WizardManager ? (WizardManager) obj : null;
                if (wizardManager != null && (breadcrumbs = wizardManager.getBreadcrumbs()) != null) {
                    OnBoardingContent onBoardingContent = new OnBoardingContent(context, null, 0, 6, null);
                    onBoardingContent.setContentPadding(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin24));
                    List<WizardBreadcrumb> list = breadcrumbs;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    int i2 = 0;
                    for (Object obj2 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        WizardBreadcrumb wizardBreadcrumb = (WizardBreadcrumb) obj2;
                        if (wizardBreadcrumb.getStatus() == WizardBreadcrumb.Status.DONE) {
                            style = OnBoardingContentItem.Style.Done;
                        } else {
                            if (wizardBreadcrumb.getStatus() == WizardBreadcrumb.Status.TODO) {
                                Iterator<WizardBreadcrumb> it = breadcrumbs.iterator();
                                int i4 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        i4 = -1;
                                        break;
                                    }
                                    if (it.next().getStatus() == WizardBreadcrumb.Status.TODO) {
                                        break;
                                    }
                                    i4++;
                                }
                                if (i4 == i2) {
                                    style = OnBoardingContentItem.Style.Active;
                                }
                            }
                            style = OnBoardingContentItem.Style.Inactive;
                        }
                        arrayList.add(new OnBoardingContent.ContentWrapper(style, String.valueOf(i3), MfS.INSTANCE.smithers(wizardBreadcrumb.getTitle(), new MfSParam[0]), null, null, 24, null));
                        i2 = i3;
                    }
                    onBoardingContent.setContent(null, null, arrayList, com.moneyfarm.designSystem.R.drawable.divider_transparent_24dp);
                    view = onBoardingContent;
                }
                view = view;
            }
            String smithers = MfS.INSTANCE.smithers("wizard." + key + ".exitPrompt.title", new MfSParam[0]);
            String smithers2 = MfS.INSTANCE.smithers("wizard." + key + ".exitPrompt.markdown", new MfSParam[0]);
            String smithers3 = MfS.INSTANCE.smithers("wizard." + key + ".exitPrompt.cta.exitWizard", new MfSParam[0]);
            String smithers4 = MfS.INSTANCE.smithers("wizard." + key + ".exitPrompt.cta.closePrompt", new MfSParam[0]);
            BottomSheetWrapContentContent customContent = new BottomSheetWrapContentContent(context, null, 0, 6, null).setHeader(smithers).setText(smithers2).setCustomContent(view);
            final BottomSheetWrapContentDialog show = new BottomSheetWrapContentDialog().show(wizardFlowFragment, customContent);
            customContent.setButton(smithers3, ButtonSimple.Style.Secondary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.WizardFlowActivity$WizardFlowFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WizardFlowActivity.WizardFlowFragment.onAttach$lambda$10$lambda$9$lambda$8$lambda$6(BottomSheetWrapContentDialog.this, wizardFlowFragment, view2);
                }
            });
            customContent.setButton(smithers4, ButtonSimple.Style.Primary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.WizardFlowActivity$WizardFlowFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BottomSheetWrapContentDialog.this.dismiss();
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAttach$lambda$10$lambda$9$lambda$8$lambda$6(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, final WizardFlowFragment wizardFlowFragment, View view) {
            bottomSheetWrapContentDialog.dismiss();
            MfAbsFragment.updateMe$default(wizardFlowFragment, null, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardFlowActivity$WizardFlowFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onAttach$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5;
                    onAttach$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5 = WizardFlowActivity.WizardFlowFragment.onAttach$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5(WizardFlowActivity.WizardFlowFragment.this, (UserEntity) obj);
                    return onAttach$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5;
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onAttach$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5(WizardFlowFragment wizardFlowFragment, UserEntity it) {
            Intrinsics.checkNotNullParameter(it, "it");
            FragmentActivity activity = wizardFlowFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
        
            if (r0 == null) goto L13;
         */
        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment, com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onCreate(Bundle savedInstanceState) {
            Pair[] pairArr;
            Object obj;
            super.onCreate(savedInstanceState);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = getArguments();
            if (arguments != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = arguments.getSerializable(WizardFlowActivity.PARAM_QUERY_PARAMS, Pair[].class);
                } else {
                    Object serializable = arguments.getSerializable(WizardFlowActivity.PARAM_QUERY_PARAMS);
                    if (!(serializable instanceof Pair[])) {
                        serializable = null;
                    }
                    obj = (Serializable) ((Pair[]) serializable);
                }
                pairArr = (Pair[]) obj;
            }
            pairArr = new Pair[0];
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                arrayList.add(Unit.INSTANCE);
            }
            getParams().put(WizardFlowActivity.PARAM_QUERY_PARAMS, linkedHashMap);
            getParams().put(WizardFlowActivity.PARAM_MANAGER, AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(WizardManager.class), null, new Function0() { // from class: com.moneyfarm.sections.wizard.WizardFlowActivity$WizardFlowFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder onCreate$lambda$12;
                    onCreate$lambda$12 = WizardFlowActivity.WizardFlowFragment.onCreate$lambda$12(WizardFlowActivity.WizardFlowFragment.this);
                    return onCreate$lambda$12;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder onCreate$lambda$12(WizardFlowFragment wizardFlowFragment) {
            return ParametersHolderKt.parametersOf(LifecycleOwnerKt.getLifecycleScope(wizardFlowFragment));
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment, androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            ViewGroup btnsContainer = getBtnsContainer();
            if (btnsContainer != null) {
                btnsContainer.removeAllViews();
            }
            ViewGroup progressContainer = getProgressContainer();
            if (progressContainer == null) {
                return;
            }
            progressContainer.removeAllViews();
            this.binding = WizardProgressBarBinding.inflate(LayoutInflater.from(progressContainer.getContext()), progressContainer, true);
            setProgressVisibility(false);
            customizeToolbar(getToolbar());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public ViewGroup getBtnsContainer() {
            View btnsContainer = super.getBtnsContainer();
            if (btnsContainer instanceof ViewGroup) {
                return (ViewGroup) btnsContainer;
            }
            return null;
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void setupPages() {
            OnBackPressedDispatcher onBackPressedDispatcher;
            getPages().clear();
            Bundle arguments = getArguments();
            Wizard.Type type = null;
            String string = arguments != null ? arguments.getString(WizardFlowActivity.PARAM_WIZARD) : null;
            Wizard.Type[] values = Wizard.Type.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Wizard.Type type2 = values[i];
                Wizard.Type type3 = type2;
                if (string != null && StringsKt.equals(string, type3.getKey(), true)) {
                    type = type2;
                    break;
                }
                i++;
            }
            Wizard.Type type4 = type;
            switch (type4 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type4.ordinal()]) {
                case 1:
                    getPages().add(AbsPage.Page.StarterPageOnBoarding);
                    return;
                case 2:
                    getPages().add(AbsPage.Page.StarterPageAddBankAccount);
                    return;
                case 3:
                    getPages().add(AbsPage.Page.StarterPageAddFunds);
                    return;
                case 4:
                    getPages().add(AbsPage.Page.StarterPageCreateSipp);
                    return;
                case 5:
                    getPages().add(AbsPage.Page.StarterPageDisinvestment);
                    return;
                case 6:
                    getPages().add(AbsPage.Page.StarterPageInitialFunding);
                    return;
                case 7:
                    getPages().add(AbsPage.Page.StarterPageJisaBeneficiaryUpdate);
                    return;
                case 8:
                    getPages().add(AbsPage.Page.StarterPagePersonalDetailsUpdate);
                    return;
                case 9:
                    getPages().add(AbsPage.Page.StarterPagePip);
                    return;
                case 10:
                    getPages().add(AbsPage.Page.StarterPagePortfolioCreation);
                    return;
                case 11:
                    getPages().add(AbsPage.Page.StarterPageShareInvesting);
                    return;
                case 12:
                    getPages().add(AbsPage.Page.StarterPageTransferJISA);
                    return;
                case 13:
                    getPages().add(AbsPage.Page.StarterPageTransferSIPP);
                    return;
                case 14:
                    getPages().add(AbsPage.Page.StarterPagePensionMiniJourney);
                    return;
                case 15:
                    getPages().add(AbsPage.Page.StarterPageWithdrawal);
                    return;
                case 16:
                    getPages().add(AbsPage.Page.StarterPageIdentificationDocumentUpdate);
                    return;
                default:
                    FragmentActivity activity = getActivity();
                    if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                        return;
                    }
                    onBackPressedDispatcher.onBackPressed();
                    return;
            }
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void clearPages() {
            super.clearPages();
            setProgressVisibility(false);
            resetProgress();
        }

        public final void setPage(AbsPage.Page page) {
            Intrinsics.checkNotNullParameter(page, "page");
            getPages().add(page);
            setLoading(false);
            goNext();
        }

        public final void removeLastPage() {
            getPages().remove(CollectionsKt.getLastIndex(getPages()));
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void onFinished() {
            updateMeAndRelaunchDashboard();
        }

        public final Map<String, String> getQueryParams() {
            Object obj = getParams().get(WizardFlowActivity.PARAM_QUERY_PARAMS);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            return (Map) obj;
        }

        private final void resetProgress() {
            LinearLayout linearLayout;
            WizardProgressBarBinding wizardProgressBarBinding = this.binding;
            if (wizardProgressBarBinding == null || (linearLayout = wizardProgressBarBinding.wizardProgressBar) == null) {
                return;
            }
            linearLayout.removeAllViews();
        }

        public final void setProgressVisibility(boolean visible) {
            LinearLayout linearLayout;
            WizardProgressBarBinding wizardProgressBarBinding = this.binding;
            if (wizardProgressBarBinding == null || (linearLayout = wizardProgressBarBinding.wizardProgress) == null) {
                return;
            }
            linearLayout.setVisibility(visible ? 0 : 8);
        }

        public final void setProgress(String title, int current, int max) {
            TextView textView;
            LinearLayout linearLayout;
            int i;
            WizardProgressBarBinding wizardProgressBarBinding = this.binding;
            if (wizardProgressBarBinding != null && (linearLayout = wizardProgressBarBinding.wizardProgressBar) != null) {
                linearLayout.removeAllViews();
                for (int i2 = 0; i2 < max; i2++) {
                    ImageView root = WizardProgressBarItemBinding.inflate(LayoutInflater.from(linearLayout.getContext()), linearLayout, false).getRoot();
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (i2 < current) {
                        i = com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveRegular;
                    } else if (i2 == current) {
                        i = com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular;
                    } else {
                        i = com.moneyfarm.designSystem.R.color.AccentTokenSecondaryLight;
                    }
                    root.setColorFilter(DSExtensionsKt.tokenToColor(context, i));
                    linearLayout.addView(root);
                }
            }
            WizardProgressBarBinding wizardProgressBarBinding2 = this.binding;
            if (wizardProgressBarBinding2 == null || (textView = wizardProgressBarBinding2.wizardProgressLabel) == null) {
                return;
            }
            DSExtensionsKt.setTextAndHideIfEmpty(textView, title);
        }

        @Override // com.moneyfarm.MfAbsFragment
        public void customizeToolbar(final Toolbar toolbar) {
            if (toolbar == null) {
                return;
            }
            toolbar.getMenu().clear();
            toolbar.inflateMenu(R.menu.talk_to_us_menu);
            ContactUsBottomSheet contactUsBottomSheet = this.mContactUsBottomSheet;
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            contactUsBottomSheet.bind(context, toolbar.getMenu().findItem(R.id.action_talk_to_us));
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.wizard.WizardFlowActivity$WizardFlowFragment$$ExternalSyntheticLambda3
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$15;
                    customizeToolbar$lambda$15 = WizardFlowActivity.WizardFlowFragment.customizeToolbar$lambda$15(WizardFlowActivity.WizardFlowFragment.this, toolbar, menuItem);
                    return customizeToolbar$lambda$15;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean customizeToolbar$lambda$15(WizardFlowFragment wizardFlowFragment, Toolbar toolbar, MenuItem menuItem) {
            ContactUsBottomSheet contactUsBottomSheet = wizardFlowFragment.mContactUsBottomSheet;
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
        }

        @Override // com.moneyfarm.MfAbsFragment
        public void setupToolbarNavigationIcon(boolean showClose) {
            Toolbar toolbar = getToolbar();
            if (toolbar == null) {
                return;
            }
            if (showClose) {
                Bundle arguments = getArguments();
                Wizard.Type type = null;
                String string = arguments != null ? arguments.getString(WizardFlowActivity.PARAM_WIZARD) : null;
                Wizard.Type[] values = Wizard.Type.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Wizard.Type type2 = values[i];
                    Wizard.Type type3 = type2;
                    if (string != null && StringsKt.equals(string, type3.getKey(), true)) {
                        type = type2;
                        break;
                    }
                    i++;
                }
                Wizard.Type type4 = type;
                if ((type4 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type4.ordinal()]) != 1) {
                    toolbar.setNavigationIcon(com.moneyfarm.designSystem.R.drawable.ic_navigation_close);
                    return;
                }
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("home-08");
                Context context = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                toolbar.setNavigationIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
                return;
            }
            toolbar.setNavigationIcon(R.drawable.ic_navigation_back);
        }
    }
}
