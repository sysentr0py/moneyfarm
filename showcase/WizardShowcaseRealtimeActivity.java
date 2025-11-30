package com.moneyfarm.showcase;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardEntryPoint;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.showcase.WizardShowcaseRealtimeActivity;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: WizardShowcaseRealtimeActivity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseRealtimeActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "WizardShowcaseRealtimeFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardShowcaseRealtimeActivity extends MfAbsPinActivity {
    private static final String PARAM_STEP_INDEX = "PREF_INDEX";
    private AbsPagerWrapperFragment fragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: WizardShowcaseRealtimeActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseRealtimeActivity$Companion;", "", "<init>", "()V", "PARAM_STEP_INDEX", "", "show", "", "context", "Landroid/content/Context;", "stepIndex", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void show(Context context, int stepIndex) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) WizardShowcaseRealtimeActivity.class).putExtra(WizardShowcaseRealtimeActivity.PARAM_STEP_INDEX, stepIndex));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.showcase.WizardShowcaseRealtimeActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = WizardShowcaseRealtimeActivity.onCreate$lambda$0(WizardShowcaseRealtimeActivity.this, (OnBackPressedCallback) obj);
                return onCreate$lambda$0;
            }
        });
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        WizardShowcaseRealtimeFragment newInstance = WizardShowcaseRealtimeFragment.INSTANCE.newInstance(getIntent().getIntExtra(PARAM_STEP_INDEX, 0));
        this.fragment = newInstance;
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, newInstance).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(WizardShowcaseRealtimeActivity wizardShowcaseRealtimeActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        AbsPagerWrapperFragment absPagerWrapperFragment = wizardShowcaseRealtimeActivity.fragment;
        if (absPagerWrapperFragment != null && absPagerWrapperFragment.canGoBack()) {
            return Unit.INSTANCE;
        }
        addCallback.setEnabled(false);
        wizardShowcaseRealtimeActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* compiled from: WizardShowcaseRealtimeActivity.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseRealtimeActivity$WizardShowcaseRealtimeFragment;", "Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setupPages", "", "onFinished", "realtimeStepObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/moneyfarm/data/legacy/WizardStep;", "showcaseViewModel", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class WizardShowcaseRealtimeFragment extends WizardFlowActivity.WizardFlowFragment {
        private static final String PARAM_QUERY_PARAMS = "PARAM_QUERY_PARAMS";
        private final Observer<List<WizardStep>> realtimeStepObserver = new Observer() { // from class: com.moneyfarm.showcase.WizardShowcaseRealtimeActivity$WizardShowcaseRealtimeFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WizardShowcaseRealtimeActivity.WizardShowcaseRealtimeFragment.realtimeStepObserver$lambda$2(WizardShowcaseRealtimeActivity.WizardShowcaseRealtimeFragment.this, (List) obj);
            }
        };
        private final WizardShowcaseViewModel showcaseViewModel = (WizardShowcaseViewModel) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.class), null, new Function0() { // from class: com.moneyfarm.showcase.WizardShowcaseRealtimeActivity$WizardShowcaseRealtimeFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder showcaseViewModel$lambda$3;
                showcaseViewModel$lambda$3 = WizardShowcaseRealtimeActivity.WizardShowcaseRealtimeFragment.showcaseViewModel$lambda$3(WizardShowcaseRealtimeActivity.WizardShowcaseRealtimeFragment.this);
                return showcaseViewModel$lambda$3;
            }
        });

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Override // com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment, com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void onFinished() {
        }

        /* compiled from: WizardShowcaseRealtimeActivity.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseRealtimeActivity$WizardShowcaseRealtimeFragment$Companion;", "", "<init>", "()V", "PARAM_QUERY_PARAMS", "", "newInstance", "Lcom/moneyfarm/showcase/WizardShowcaseRealtimeActivity$WizardShowcaseRealtimeFragment;", "stepIndex", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final WizardShowcaseRealtimeFragment newInstance(int stepIndex) {
                WizardShowcaseRealtimeFragment wizardShowcaseRealtimeFragment = new WizardShowcaseRealtimeFragment();
                Bundle bundle = new Bundle();
                bundle.putInt(WizardShowcaseRealtimeActivity.PARAM_STEP_INDEX, stepIndex);
                bundle.putSerializable("PARAM_QUERY_PARAMS", (Serializable) new Pair[0]);
                wizardShowcaseRealtimeFragment.setArguments(bundle);
                return wizardShowcaseRealtimeFragment;
            }
        }

        @Override // com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment, com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void setupPages() {
            getPages().clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void realtimeStepObserver$lambda$2(WizardShowcaseRealtimeFragment wizardShowcaseRealtimeFragment, List steps) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            WizardStep wizardStep = (WizardStep) steps.get(wizardShowcaseRealtimeFragment.requireArguments().getInt(WizardShowcaseRealtimeActivity.PARAM_STEP_INDEX));
            Object obj = wizardShowcaseRealtimeFragment.getParams().get(WizardFlowActivity.PARAM_MANAGER);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.moneyfarm.sections.wizard.WizardManager");
            WizardManager wizardManager = (WizardManager) obj;
            String id = wizardStep.getId();
            if (id == null) {
                id = "Step " + wizardShowcaseRealtimeFragment.requireArguments().getInt(WizardShowcaseRealtimeActivity.PARAM_STEP_INDEX);
            }
            wizardManager.setFlowTitle(id);
            wizardManager.handleStepResponse(wizardShowcaseRealtimeFragment, Wizard.Type.RemoteShowcase, new WizardEntryPoint("flowId", AddPensionActivity.STEP_ID), CollectionsKt.emptyList(), wizardStep, MapsKt.emptyMap(), MapsKt.emptyMap());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder showcaseViewModel$lambda$3(WizardShowcaseRealtimeFragment wizardShowcaseRealtimeFragment) {
            return ParametersHolderKt.parametersOf(LifecycleOwnerKt.getLifecycleScope(wizardShowcaseRealtimeFragment));
        }

        @Override // com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment, com.moneyfarm.fragments.AbsPagerWrapperFragment, androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            this.showcaseViewModel.getRealtimeStepsLiveData().observe(getViewLifecycleOwner(), this.realtimeStepObserver);
            this.showcaseViewModel.attachFirebaseListener();
        }
    }
}
