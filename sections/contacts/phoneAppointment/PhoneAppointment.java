package com.moneyfarm.sections.contacts.phoneAppointment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt;
import com.moneyfarm.sections.contacts.models.PhoneAppointmentUiState;
import com.moneyfarm.ui.common.TimeSlotPickerActivity;
import com.moneyfarm.ui.compose.BookAppointmentData;
import com.moneyfarm.ui.compose.PhoneData;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import com.moneyfarm.utils.MfTimeUtil;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PhoneAppointment.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0014J\n\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001dH\u0002J\u0016\u0010\u001e\u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0 H\u0002R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006!²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/contacts/phoneAppointment/PhoneAppointment;", "Lcom/moneyfarm/sections/contacts/phoneAppointment/AbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getHeaderTitle", "", "getHeaderSubtitle", "getHeaderCaption", "getBtnContinueLabel", "viewModel", "Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "getViewModel", "()Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setup", "Landroidx/compose/ui/platform/ComposeView;", "onBookAppointmentResult", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState;", "appointmentsState", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$AppointmentsUiState;", "loading", "", "error", "slotsLabel", "bookAppointmentData", "Lcom/moneyfarm/ui/compose/BookAppointmentData;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PhoneAppointment extends AbsFragment {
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

    public PhoneAppointment() {
        final PhoneAppointment phoneAppointment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = PhoneAppointment.viewModel_delegate$lambda$0(PhoneAppointment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VMPhoneAppointment>() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$special$$inlined$activityViewModel$default$2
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

    /* JADX INFO: Access modifiers changed from: private */
    public final VMPhoneAppointment getViewModel() {
        return (VMPhoneAppointment) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(PhoneAppointment phoneAppointment) {
        return ParametersHolderKt.parametersOf(phoneAppointment.getParent().getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        getViewModel().getCellVM().stubSetup();
        setup(composeView);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PhoneAppointment$onViewCreated$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new PhoneAppointment$onViewCreated$2(this, view, null), 3, null);
        VMPhoneAppointment viewModel = getViewModel();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewModel.init(context);
        getViewModel().getCellVM().fetchTimeSlots();
    }

    private final void setup(ComposeView view) {
        if (view != null) {
            view.setContent(ComposableLambdaKt.composableLambdaInstance(56796206, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PhoneAppointment.setup$lambda$36(PhoneAppointment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36(final PhoneAppointment phoneAppointment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C83@3441L7,85@3497L29,86@3595L29,88@3653L74,89@3753L70,90@3854L287,97@4181L1899,136@6118L58,136@6094L82,139@6211L185,139@6189L207,146@6425L1144,146@6410L1159:PhoneAppointment.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(56796206, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment.setup.<anonymous> (PhoneAppointment.kt:83)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(phoneAppointment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            final State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(phoneAppointment.getViewModel().getCellVM().getWeekEntryFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            ComposerKt.sourceInformationMarkerStart(composer, -1253412712, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean z;
                        z = PhoneAppointment.setup$lambda$36$lambda$5$lambda$4(State.this, collectAsStateWithLifecycle2);
                        return Boolean.valueOf(z);
                    }
                });
                composer.updateRememberedValue(rememberedValue);
            }
            State state = (State) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1253409516, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean z;
                        z = PhoneAppointment.setup$lambda$36$lambda$8$lambda$7(State.this, collectAsStateWithLifecycle2);
                        return Boolean.valueOf(z);
                    }
                });
                composer.updateRememberedValue(rememberedValue2);
            }
            State state2 = (State) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1253406067, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String str;
                        str = PhoneAppointment.setup$lambda$36$lambda$12$lambda$11(PhoneAppointment.this, collectAsStateWithLifecycle2);
                        return str;
                    }
                });
                composer.updateRememberedValue(rememberedValue3);
            }
            final State state3 = (State) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1253393991, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        BookAppointmentData bookAppointmentData;
                        bookAppointmentData = PhoneAppointment.setup$lambda$36$lambda$21$lambda$20(PhoneAppointment.this, state3, collectAsStateWithLifecycle2, context);
                        return bookAppointmentData;
                    }
                });
                composer.updateRememberedValue(rememberedValue4);
            }
            final State state4 = (State) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean valueOf = Boolean.valueOf(setup$lambda$36$lambda$6(state));
            ComposerKt.sourceInformationMarkerStart(composer, -1253333848, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(phoneAppointment);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = (Function2) new PhoneAppointment$setup$1$1$1(phoneAppointment, state, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 0);
            Boolean valueOf2 = Boolean.valueOf(setup$lambda$36$lambda$9(state2));
            ComposerKt.sourceInformationMarkerStart(composer, -1253330745, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context) | composer.changedInstance(phoneAppointment);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = (Function2) new PhoneAppointment$setup$1$2$1(context, phoneAppointment, state2, null);
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer, 0);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1191296050, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PhoneAppointment.setup$lambda$36$lambda$35(PhoneAppointment.this, collectAsStateWithLifecycle, state4, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setup$lambda$36$lambda$5$lambda$4(State state, State state2) {
        return setup$lambda$36$lambda$2(state).getLoading() || setup$lambda$36$lambda$3(state2).getLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setup$lambda$36$lambda$8$lambda$7(State state, State state2) {
        return setup$lambda$36$lambda$2(state).getError() || setup$lambda$36$lambda$3(state2).getError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$36$lambda$12$lambda$11(PhoneAppointment phoneAppointment, State state) {
        String formatTimeShort;
        String selectedSlot = setup$lambda$36$lambda$3(state).getSelectedSlot();
        return (selectedSlot == null || (formatTimeShort = MfStringUtils.INSTANCE.formatTimeShort(MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(selectedSlot))) == null) ? phoneAppointment.getViewModel().getCellVM().getTimeSlotsEmpty() : formatTimeShort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookAppointmentData setup$lambda$36$lambda$21$lambda$20(final PhoneAppointment phoneAppointment, State state, final State state2, final Context context) {
        String daysTitle = phoneAppointment.getViewModel().getCellVM().getDaysTitle();
        String daysCtaPrev = phoneAppointment.getViewModel().getCellVM().getDaysCtaPrev();
        if (!phoneAppointment.getViewModel().getCellVM().showPrevWeek()) {
            daysCtaPrev = null;
        }
        return new BookAppointmentData(daysTitle, daysCtaPrev, phoneAppointment.getViewModel().getCellVM().getDaysCtaNext(), setup$lambda$36$lambda$13(state), setup$lambda$36$lambda$3(state2).getSelectedSlot() != null, setup$lambda$36$lambda$3(state2).getWeekEntry(), setup$lambda$36$lambda$3(state2).getSelectedDay(), new PhoneAppointment$setup$1$bookAppointmentData$2$1$2(phoneAppointment.getViewModel().getCellVM()), new PhoneAppointment$setup$1$bookAppointmentData$2$1$3(phoneAppointment.getViewModel().getCellVM()), new PhoneAppointment$setup$1$bookAppointmentData$2$1$4(phoneAppointment.getViewModel().getCellVM()), new Function1() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PhoneAppointment.setup$lambda$36$lambda$21$lambda$20$lambda$15(PhoneAppointment.this, (VMCellPhoneAppointment.DayEntry) obj);
                return unit;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = PhoneAppointment.setup$lambda$36$lambda$21$lambda$20$lambda$16(PhoneAppointment.this);
                return unit;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = PhoneAppointment.setup$lambda$36$lambda$21$lambda$20$lambda$17(PhoneAppointment.this);
                return unit;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = PhoneAppointment.setup$lambda$36$lambda$21$lambda$20$lambda$19(context, phoneAppointment, state2);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$21$lambda$20$lambda$15(PhoneAppointment phoneAppointment, VMCellPhoneAppointment.DayEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        phoneAppointment.getViewModel().onDaySelected(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$21$lambda$20$lambda$16(PhoneAppointment phoneAppointment) {
        phoneAppointment.getViewModel().onDaySelected(null);
        phoneAppointment.getViewModel().getCellVM().onPrevWeek();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$21$lambda$20$lambda$17(PhoneAppointment phoneAppointment) {
        phoneAppointment.getViewModel().onDaySelected(null);
        phoneAppointment.getViewModel().getCellVM().onNextWeek();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$21$lambda$20$lambda$19(Context context, final PhoneAppointment phoneAppointment, State state) {
        List<String> emptyList;
        TimeSlotPickerActivity.Companion companion = TimeSlotPickerActivity.INSTANCE;
        String timeSlotsPickerTitle = phoneAppointment.getViewModel().getCellVM().getTimeSlotsPickerTitle();
        String timeSlotsPickerConfirm = phoneAppointment.getViewModel().getCellVM().getTimeSlotsPickerConfirm();
        VMCellPhoneAppointment.DayEntry selectedDay = setup$lambda$36$lambda$3(state).getSelectedDay();
        if (selectedDay == null || (emptyList = selectedDay.getSlots()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        companion.launch(context, timeSlotsPickerTitle, timeSlotsPickerConfirm, emptyList, setup$lambda$36$lambda$3(state).getSelectedSlot(), new Function1() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PhoneAppointment.setup$lambda$36$lambda$21$lambda$20$lambda$19$lambda$18(PhoneAppointment.this, (String) obj);
                return unit;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$21$lambda$20$lambda$19$lambda$18(PhoneAppointment phoneAppointment, String str) {
        phoneAppointment.getViewModel().onSlotSelected(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$35(final PhoneAppointment phoneAppointment, final State state, final State state2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@6451L1104,147@6443L1112:PhoneAppointment.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1191296050, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment.setup.<anonymous>.<anonymous> (PhoneAppointment.kt:147)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-691023250, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PhoneAppointment.setup$lambda$36$lambda$35$lambda$34(PhoneAppointment.this, state, state2, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$35$lambda$34(final PhoneAppointment phoneAppointment, State state, State state2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@6651L36,152@6743L38,153@6825L22,154@6891L22,155@6952L26,159@7241L274,148@6473L1064:PhoneAppointment.kt#f5e4up");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-691023250, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment.setup.<anonymous>.<anonymous>.<anonymous> (PhoneAppointment.kt:148)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PhoneAppointmentUiState phoneAppointmentUiState = setup$lambda$36$lambda$2(state);
            VMPhoneAppointment viewModel = phoneAppointment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1646594066, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(viewModel);
            PhoneAppointment$setup$1$3$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PhoneAppointment$setup$1$3$1$1$1(viewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            VMPhoneAppointment viewModel2 = phoneAppointment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1646597012, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(viewModel2);
            PhoneAppointment$setup$1$3$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PhoneAppointment$setup$1$3$1$2$1(viewModel2);
                composer.updateRememberedValue(rememberedValue2);
            }
            KFunction kFunction2 = (KFunction) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            VMPhoneAppointment viewModel3 = phoneAppointment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1646599620, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(viewModel3);
            PhoneAppointment$setup$1$3$1$3$1 rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new PhoneAppointment$setup$1$3$1$3$1(viewModel3);
                composer.updateRememberedValue(rememberedValue3);
            }
            KFunction kFunction3 = (KFunction) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            VMPhoneAppointment viewModel4 = phoneAppointment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1646601732, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(viewModel4);
            PhoneAppointment$setup$1$3$1$4$1 rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new PhoneAppointment$setup$1$3$1$4$1(viewModel4);
                composer.updateRememberedValue(rememberedValue4);
            }
            KFunction kFunction4 = (KFunction) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            VMPhoneAppointment viewModel5 = phoneAppointment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1646603688, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(viewModel5);
            PhoneAppointment$setup$1$3$1$5$1 rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new PhoneAppointment$setup$1$3$1$5$1(viewModel5);
                composer.updateRememberedValue(rememberedValue5);
            }
            KFunction kFunction5 = (KFunction) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            BookAppointmentData bookAppointmentData = setup$lambda$36$lambda$22(state2);
            String countryPrefix = phoneAppointment.getViewModel().getCountryPrefix();
            if (countryPrefix == null) {
                countryPrefix = "";
            }
            String phoneNumber = phoneAppointment.getViewModel().getPhoneNumber();
            String str = phoneNumber != null ? phoneNumber : "";
            Function0 function0 = (Function0) kFunction;
            Function0 function02 = (Function0) kFunction2;
            Function0 function03 = (Function0) kFunction3;
            Function0 function04 = (Function0) kFunction4;
            Function0 function05 = (Function0) kFunction5;
            ComposerKt.sourceInformationMarkerStart(composer, 1646613184, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(phoneAppointment);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointment$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit unit;
                        unit = PhoneAppointment.setup$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32(PhoneAppointment.this, (PhoneData) obj);
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PhoneAppointmentKt.PhoneAppointment(phoneAppointmentUiState, function0, function02, function03, function04, function05, bookAppointmentData, countryPrefix, str, (Function1) rememberedValue6, null, fillMaxSize$default, composer, 0, 48, 1024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32(PhoneAppointment phoneAppointment, PhoneData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        VMPhoneAppointment viewModel = phoneAppointment.getViewModel();
        String prefix = data.getPrefix();
        if (StringsKt.isBlank(data.getPhoneNumber())) {
            prefix = null;
        }
        if (prefix == null) {
            prefix = "";
        }
        viewModel.onSetCountryPrefix(prefix);
        VMPhoneAppointment viewModel2 = phoneAppointment.getViewModel();
        String phoneNumber = StringsKt.isBlank(data.getPhoneNumber()) ? null : data.getPhoneNumber();
        viewModel2.onSetPhoneNumber(phoneNumber != null ? phoneNumber : "");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBookAppointmentResult(LiveDataResult<Unit> result) {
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
            onContinue();
        }
    }

    private static final PhoneAppointmentUiState setup$lambda$36$lambda$2(State<PhoneAppointmentUiState> state) {
        return state.getValue();
    }

    private static final VMCellPhoneAppointment.AppointmentsUiState setup$lambda$36$lambda$3(State<VMCellPhoneAppointment.AppointmentsUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setup$lambda$36$lambda$6(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setup$lambda$36$lambda$9(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final String setup$lambda$36$lambda$13(State<String> state) {
        return state.getValue();
    }

    private static final BookAppointmentData setup$lambda$36$lambda$22(State<BookAppointmentData> state) {
        return state.getValue();
    }
}
