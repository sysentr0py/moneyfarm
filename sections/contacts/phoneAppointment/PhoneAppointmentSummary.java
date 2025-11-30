package com.moneyfarm.sections.contacts.phoneAppointment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.contacts.composables.AppointmentSummaryKt;
import com.moneyfarm.sections.contacts.models.AppointmentSummaryUiState;
import com.moneyfarm.sections.contacts.phoneAppointment.AbsFragment;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PhoneAppointmentSummary.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0014J\n\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0014J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0016\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001fH\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0002R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/contacts/phoneAppointment/PhoneAppointmentSummary;", "Lcom/moneyfarm/sections/contacts/phoneAppointment/AbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "getHeaderTitle", "getHeaderSubtitle", "getHeaderCaption", "getBtnContinueLabel", "viewModel", "Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "getViewModel", "()Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onDeleteResult", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "onEditRequest", "onDeleteRequest", "showInfo", "markdown", "ctaLabel", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/contacts/models/AppointmentSummaryUiState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PhoneAppointmentSummary extends AbsFragment {
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public String getBtnContinueLabel() {
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    protected String getHeaderCaption() {
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    protected String getHeaderSubtitle() {
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    protected String getHeaderTitle() {
        return null;
    }

    public PhoneAppointmentSummary() {
        final PhoneAppointmentSummary phoneAppointmentSummary = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = PhoneAppointmentSummary.viewModel_delegate$lambda$0(PhoneAppointmentSummary.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VMPhoneAppointment>() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final VMPhoneAppointment invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function04.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(VMPhoneAppointment.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // com.moneyfarm.sections.contacts.phoneAppointment.AbsFragment, com.moneyfarm.fragments.AbsPagerFragment
    public String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17324getTalkToUsBookCallSuccessPageTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VMPhoneAppointment getViewModel() {
        return (VMPhoneAppointment) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(PhoneAppointmentSummary phoneAppointmentSummary) {
        return ParametersHolderKt.parametersOf(phoneAppointmentSummary.getParent().getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1262194273, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$11$lambda$10;
                onCreateView$lambda$11$lambda$10 = PhoneAppointmentSummary.onCreateView$lambda$11$lambda$10(PhoneAppointmentSummary.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$11$lambda$10;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11$lambda$10(final PhoneAppointmentSummary phoneAppointmentSummary, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2538L29,55@2596L573,55@2581L588:PhoneAppointmentSummary.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1262194273, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary.onCreateView.<anonymous>.<anonymous> (PhoneAppointmentSummary.kt:53)");
            }
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(phoneAppointmentSummary.getViewModel().getSummaryUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1198787941, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$11$lambda$10$lambda$9;
                    onCreateView$lambda$11$lambda$10$lambda$9 = PhoneAppointmentSummary.onCreateView$lambda$11$lambda$10$lambda$9(PhoneAppointmentSummary.this, collectAsStateWithLifecycle, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$11$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11$lambda$10$lambda$9(final PhoneAppointmentSummary phoneAppointmentSummary, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2622L533,56@2614L541:PhoneAppointmentSummary.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1198787941, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary.onCreateView.<anonymous>.<anonymous>.<anonymous> (PhoneAppointmentSummary.kt:56)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(897559713, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$11$lambda$10$lambda$9$lambda$8;
                    onCreateView$lambda$11$lambda$10$lambda$9$lambda$8 = PhoneAppointmentSummary.onCreateView$lambda$11$lambda$10$lambda$9$lambda$8(PhoneAppointmentSummary.this, state, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$11$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11$lambda$10$lambda$9$lambda$8(final PhoneAppointmentSummary phoneAppointmentSummary, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2795L15,61@2847L17,62@2900L74,65@3009L106,57@2644L493:PhoneAppointmentSummary.kt#f5e4up");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(897559713, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneAppointmentSummary.kt:57)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            AppointmentSummaryUiState onCreateView$lambda$11$lambda$10$lambda$1 = onCreateView$lambda$11$lambda$10$lambda$1(state);
            ComposerKt.sourceInformationMarkerStart(composer, -733536752, "CC(remember):PhoneAppointmentSummary.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(phoneAppointmentSummary);
            PhoneAppointmentSummary$onCreateView$1$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PhoneAppointmentSummary$onCreateView$1$1$1$1$1$1(phoneAppointmentSummary);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -733535086, "CC(remember):PhoneAppointmentSummary.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(phoneAppointmentSummary);
            PhoneAppointmentSummary$onCreateView$1$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PhoneAppointmentSummary$onCreateView$1$1$1$1$2$1(phoneAppointmentSummary);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function0 = (Function0) kFunction;
            Function0 function02 = (Function0) ((KFunction) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composer, -733533333, "CC(remember):PhoneAppointmentSummary.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(phoneAppointmentSummary);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4;
                        onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4 = PhoneAppointmentSummary.onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(PhoneAppointmentSummary.this);
                        return onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -733529813, "CC(remember):PhoneAppointmentSummary.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(phoneAppointmentSummary);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = PhoneAppointmentSummary.onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(PhoneAppointmentSummary.this, (String) obj, (String) obj2);
                        return onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AppointmentSummaryKt.AppointmentSummary(onCreateView$lambda$11$lambda$10$lambda$1, function0, function02, function03, (Function2) rememberedValue4, fillMaxSize$default, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(PhoneAppointmentSummary phoneAppointmentSummary) {
        FragmentActivity activity = phoneAppointmentSummary.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(PhoneAppointmentSummary phoneAppointmentSummary, String markdown, String ctaLabel) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        phoneAppointmentSummary.showInfo(markdown, ctaLabel);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PhoneAppointmentSummary$onViewCreated$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDeleteResult(LiveDataResult<Unit> result) {
        if (result instanceof LiveDataResult.Loading) {
            getParent().setLoading(((LiveDataResult.Loading) result).getLoading());
            return;
        }
        if ((result instanceof LiveDataResult.ErrorException) || (result instanceof LiveDataResult.Failure)) {
            getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(getContext(), MfErrorEntity.EmptyError.INSTANCE);
        } else {
            if (!(result instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            getParent().setLoading(false);
            getParent().finishActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEditRequest() {
        getViewModel().editAppointment();
        Integer valueOf = Integer.valueOf(getParent().getPages().indexOf(AbsFragment.Page.PhoneAppointment));
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            getParent().goTo(valueOf.intValue());
        } else {
            int indexOf = getParent().getPages().indexOf(AbsFragment.Page.PhoneAppointmentSummary);
            getParent().getPages().add(indexOf, AbsFragment.Page.PhoneAppointment);
            getParent().goTo(indexOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDeleteRequest() {
        PhoneAppointmentUtilsKt.showDeleteAppointmentSheet(getParent(), new PhoneAppointmentSummary$onDeleteRequest$1(getViewModel()));
    }

    private final void showInfo(final String markdown, final String ctaLabel) {
        final BottomSheetDialog showEmpty = new BottomSheetDialog().showEmpty(getParent());
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(requireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1219883824, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit showInfo$lambda$21$lambda$20;
                showInfo$lambda$21$lambda$20 = PhoneAppointmentSummary.showInfo$lambda$21$lambda$20(markdown, ctaLabel, showEmpty, (Composer) obj, ((Integer) obj2).intValue());
                return showInfo$lambda$21$lambda$20;
            }
        }));
        showEmpty.setCustomView(composeView, Integer.valueOf(R.dimen.CommonMargin0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInfo$lambda$21$lambda$20(final String str, final String str2, final BottomSheetDialog bottomSheetDialog, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@5089L808,129@5074L823:PhoneAppointmentSummary.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219883824, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary.showInfo.<anonymous>.<anonymous> (PhoneAppointmentSummary.kt:129)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1379876652, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit showInfo$lambda$21$lambda$20$lambda$19;
                    showInfo$lambda$21$lambda$20$lambda$19 = PhoneAppointmentSummary.showInfo$lambda$21$lambda$20$lambda$19(str, str2, bottomSheetDialog, (Composer) obj, ((Integer) obj2).intValue());
                    return showInfo$lambda$21$lambda$20$lambda$19;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInfo$lambda$21$lambda$20$lambda$19(String str, String str2, final BottomSheetDialog bottomSheetDialog, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C130@5111L768:PhoneAppointmentSummary.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1379876652, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary.showInfo.<anonymous>.<anonymous>.<anonymous> (PhoneAppointmentSummary.kt:130)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -751928052, "C136@5396L151,145@5785L72,141@5573L284:PhoneAppointmentSummary.kt#f5e4up");
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, 0, 0, 0, 0, composer, 48, 124);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1409717006, "CC(remember):PhoneAppointmentSummary.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(bottomSheetDialog);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentSummary$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit showInfo$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                        showInfo$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16 = PhoneAppointmentSummary.showInfo$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(BottomSheetDialog.this);
                        return showInfo$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(str2, fillMaxWidth$default, primary, null, null, null, false, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInfo$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(BottomSheetDialog bottomSheetDialog) {
        bottomSheetDialog.dismiss();
        return Unit.INSTANCE;
    }

    private static final AppointmentSummaryUiState onCreateView$lambda$11$lambda$10$lambda$1(State<AppointmentSummaryUiState> state) {
        return state.getValue();
    }
}
