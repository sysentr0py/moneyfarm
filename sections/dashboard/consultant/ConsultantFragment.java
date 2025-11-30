package com.moneyfarm.sections.dashboard.consultant;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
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
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.contacts.ContactUsBookCallActivity;
import com.moneyfarm.sections.contacts.ContactUsContentKt;
import com.moneyfarm.sections.contacts.ContactUsUtilsKt;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.UiState;
import com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt;
import com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment;
import com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: ConsultantFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0006\u0010+\u001a\u00020&J\b\u0010,\u001a\u00020&H\u0002J\b\u0010-\u001a\u00020&H\u0002J\b\u0010.\u001a\u00020&H\u0002J\u0010\u0010/\u001a\u00020&2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020&2\u0006\u00100\u001a\u000201H\u0002J\u0016\u00103\u001a\u00020&2\f\u00104\u001a\b\u0012\u0004\u0012\u00020&05H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/moneyfarm/sections/dashboard/consultant/ConsultantFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "mContactUsViewModel", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "getMContactUsViewModel", "()Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "mContactUsViewModel$delegate", "Lkotlin/Lazy;", "mVMPhoneAppointment", "Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "getMVMPhoneAppointment", "()Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "mVMPhoneAppointment$delegate", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "scrollToTop", "showChatUnavailable", "onChatSelected", "openChat", "onEditRequest", "appointment", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "onDeleteRequest", "onDeleteResult", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ConsultantFragment extends MfAbsFragment {
    public static final int $stable = 8;
    private final ActivityResultLauncher<String> activityResultLauncher;
    private ComposeView composeView;
    private CoroutineScope coroutineScope;

    /* renamed from: mContactUsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mContactUsViewModel = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.dashboard.consultant.ConsultantFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ContactUsViewModel mContactUsViewModel_delegate$lambda$1;
            mContactUsViewModel_delegate$lambda$1 = ConsultantFragment.mContactUsViewModel_delegate$lambda$1(ConsultantFragment.this);
            return mContactUsViewModel_delegate$lambda$1;
        }
    });

    /* renamed from: mVMPhoneAppointment$delegate, reason: from kotlin metadata */
    private final Lazy mVMPhoneAppointment = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.dashboard.consultant.ConsultantFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            VMPhoneAppointment mVMPhoneAppointment_delegate$lambda$4;
            mVMPhoneAppointment_delegate$lambda$4 = ConsultantFragment.mVMPhoneAppointment_delegate$lambda$4(ConsultantFragment.this);
            return mVMPhoneAppointment_delegate$lambda$4;
        }
    });
    private ScrollState scrollState;

    public ConsultantFragment() {
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.dashboard.consultant.ConsultantFragment$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ConsultantFragment.activityResultLauncher$lambda$5(ConsultantFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.activityResultLauncher = registerForActivityResult;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Consultant;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public CharSequence getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13950getHomeTabConsultantJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContactUsViewModel getMContactUsViewModel() {
        return (ContactUsViewModel) this.mContactUsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactUsViewModel mContactUsViewModel_delegate$lambda$1(ConsultantFragment consultantFragment) {
        return (ContactUsViewModel) AndroidKoinScopeExtKt.getKoinScope(consultantFragment).get(Reflection.getOrCreateKotlinClass(ContactUsViewModel.class), null, new Function0() { // from class: com.moneyfarm.sections.dashboard.consultant.ConsultantFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder mContactUsViewModel_delegate$lambda$1$lambda$0;
                mContactUsViewModel_delegate$lambda$1$lambda$0 = ConsultantFragment.mContactUsViewModel_delegate$lambda$1$lambda$0();
                return mContactUsViewModel_delegate$lambda$1$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder mContactUsViewModel_delegate$lambda$1$lambda$0() {
        return ParametersHolderKt.parametersOf(false, ContactUsViewModel.Holder.Generic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VMPhoneAppointment getMVMPhoneAppointment() {
        return (VMPhoneAppointment) this.mVMPhoneAppointment.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPhoneAppointment mVMPhoneAppointment_delegate$lambda$4(final ConsultantFragment consultantFragment) {
        final String bookACallCategory = consultantFragment.getMContactUsViewModel().getBookACallCategory();
        if (bookACallCategory == null) {
            return null;
        }
        return (VMPhoneAppointment) AndroidKoinScopeExtKt.getKoinScope(consultantFragment).get(Reflection.getOrCreateKotlinClass(VMPhoneAppointment.class), null, new Function0() { // from class: com.moneyfarm.sections.dashboard.consultant.ConsultantFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2;
                mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2 = ConsultantFragment.mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2(bookACallCategory, consultantFragment);
                return mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2(String str, ConsultantFragment consultantFragment) {
        return ParametersHolderKt.parametersOf(BundleKt.bundleOf(TuplesKt.to(ContactUsBookCallActivity.EXTRA_APPOINTMENT_CATEGORY, str), TuplesKt.to(ContactUsBookCallActivity.EXTRA_APPOINTMENT_REASON, consultantFragment.getMContactUsViewModel().getMBookACallReason())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void activityResultLauncher$lambda$5(ConsultantFragment consultantFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        Context requireContext = consultantFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ContactUsUtilsKt.onActivityResult(requireContext, isGranted.booleanValue(), new ConsultantFragment$activityResultLauncher$1$1(consultantFragment));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(132207192, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.consultant.ConsultantFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$10$lambda$9;
                onCreateView$lambda$10$lambda$9 = ConsultantFragment.onCreateView$lambda$10$lambda$9(ConsultantFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$10$lambda$9;
            }
        }));
        this.composeView = composeView;
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9(ConsultantFragment consultantFragment, Composer composer, int i) {
        ScrollState scrollState;
        ComposerKt.sourceInformation(composer, "C89@3985L24,90@4036L21,91@4070L527:ConsultantFragment.kt#i8c49c");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132207192, i, -1, "com.moneyfarm.sections.dashboard.consultant.ConsultantFragment.onCreateView.<anonymous>.<anonymous> (ConsultantFragment.kt:89)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            consultantFragment.coroutineScope = (CoroutineScope) rememberedValue;
            consultantFragment.scrollState = ScrollKt.rememberScrollState(0, composer, 0, 1);
            Modifier.Companion companion = Modifier.INSTANCE;
            ScrollState scrollState2 = consultantFragment.scrollState;
            if (scrollState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollState");
                scrollState = null;
            } else {
                scrollState = scrollState2;
            }
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(companion, scrollState, false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1903576969, "C98@4425L16,99@4489L15,100@4548L17,94@4171L412:ConsultantFragment.kt#i8c49c");
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            UiState uiState = (UiState) SnapshotStateKt.collectAsState(consultantFragment.getMContactUsViewModel().getUiStateFlow(), null, composer, 0, 1).getValue();
            ComposerKt.sourceInformationMarkerStart(composer, 1585436141, "CC(remember):ConsultantFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(consultantFragment);
            ConsultantFragment$onCreateView$1$1$1$1$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new ConsultantFragment$onCreateView$1$1$1$1$1(consultantFragment);
                composer.updateRememberedValue(rememberedValue2);
            }
            KFunction kFunction = (KFunction) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1585438031, "CC(remember):ConsultantFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(consultantFragment);
            ConsultantFragment$onCreateView$1$1$1$2$1 rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new ConsultantFragment$onCreateView$1$1$1$2$1(consultantFragment);
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ContactUsContentKt.ContactUsContent(uiState, (Function1) kFunction, (Function1) ((KFunction) rememberedValue3), m1222paddingVpY3zN4, composer, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ConsultantFragment$onViewCreated$1(this, view, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ConsultantFragment$onViewCreated$2(this, view, null), 3, null);
        VMPhoneAppointment mVMPhoneAppointment = getMVMPhoneAppointment();
        if (mVMPhoneAppointment != null) {
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new ConsultantFragment$onViewCreated$3$1(this, mVMPhoneAppointment, null), 3, null);
        }
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(Toolbar toolbar) {
        ToolbarUtils.setupForTitle$default(ToolbarUtils.INSTANCE, toolbar, 0, 1, null);
    }

    public final void scrollToTop() {
        CoroutineScope coroutineScope;
        CoroutineScope coroutineScope2 = this.coroutineScope;
        if (coroutineScope2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            coroutineScope = null;
        } else {
            coroutineScope = coroutineScope2;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ConsultantFragment$scrollToTop$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showChatUnavailable() {
        ComposeView composeView = this.composeView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            composeView = null;
        }
        Context context = composeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        ContactUsUtilsKt.showChatUnavailable(context, childFragmentManager, getMContactUsViewModel().getChatUnavailableTitle(), getMContactUsViewModel().getChatUnavailableMessage(), getMContactUsViewModel().getChatUnavailableCtaClose());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChatSelected() {
        if (Build.VERSION.SDK_INT >= 33) {
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            if (companion.canPostNotifications(requireContext)) {
                openChat();
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                PermissionUtils.INSTANCE.requestPermissionPostNotifications(activity, this.activityResultLauncher);
                return;
            } else {
                openChat();
                return;
            }
        }
        openChat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openChat() {
        getMContactUsViewModel().setLoading(true);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ConsultantFragment$openChat$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEditRequest(AppointmentEntity appointment) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        PhoneAppointmentUtilsKt.onEditAppointmentRequest(requireContext, appointment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDeleteRequest(AppointmentEntity appointment) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ConsultantFragment consultantFragment = this;
        VMPhoneAppointment mVMPhoneAppointment = getMVMPhoneAppointment();
        PhoneAppointmentUtilsKt.onDeleteAppointmentRequest(requireContext, appointment, consultantFragment, mVMPhoneAppointment != null ? new ConsultantFragment$onDeleteRequest$1$1(mVMPhoneAppointment) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDeleteResult(LiveDataResult<Unit> result) {
        Context context;
        if (result instanceof LiveDataResult.Loading) {
            setLoading(((LiveDataResult.Loading) result).getLoading());
            return;
        }
        if ((result instanceof LiveDataResult.ErrorException) || (result instanceof LiveDataResult.Failure)) {
            setLoading(false);
            MfAlertUtils.INSTANCE.showError(getContext(), MfErrorEntity.EmptyError.INSTANCE);
        } else {
            if (!(result instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            setLoading(false);
            View view = getView();
            if (view == null || (context = view.getContext()) == null) {
                return;
            }
            getMContactUsViewModel().setup(context);
        }
    }
}
