package com.moneyfarm.sections.quickactions;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* compiled from: MoreQuickActionsSheetFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u0019*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u0014\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/quickactions/MoreQuickActionsSheetFragment;", "CustomActionType", "Landroid/os/Parcelable;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "onCreateDialog", "Landroid/app/Dialog;", "quickActionClickHandler", "action", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "trackingEvent", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MoreQuickActionsSheetFragment<CustomActionType extends Parcelable> extends MfBottomSheetFragment {
    private static final String ACTIONS_LIST_KEY = "actions";
    private static final String ACTION_KEY = "action";
    private static final String REQUEST_KEY;
    private static final String TRACKING_EVENT_KEY = "tracking_event";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = MfBottomSheetFragment.$stable;

    public /* synthetic */ MoreQuickActionsSheetFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MoreQuickActionsSheetFragment() {
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-957188990, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = MoreQuickActionsSheetFragment.onViewCreated$lambda$2(MoreQuickActionsSheetFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(MoreQuickActionsSheetFragment moreQuickActionsSheetFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C52@2431L25,46@2124L346:MoreQuickActionsSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-957188990, i, -1, "com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment.onViewCreated.<anonymous> (MoreQuickActionsSheetFragment.kt:45)");
            }
            Bundle arguments = moreQuickActionsSheetFragment.getArguments();
            if (arguments != null) {
                Parcelable[] parcelableArray = BundleCompat.getParcelableArray(arguments, ACTIONS_LIST_KEY, QuickActionUIModel.class);
                Intrinsics.checkNotNull(parcelableArray, "null cannot be cast to non-null type kotlin.Array<com.moneyfarm.sections.quickactions.QuickActionUIModel<CustomActionType of com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment>>");
                QuickActionUIModel[] quickActionUIModelArr = (QuickActionUIModel[]) parcelableArray;
                ComposerKt.sourceInformationMarkerStart(composer, -735606469, "CC(remember):MoreQuickActionsSheetFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(moreQuickActionsSheetFragment);
                MoreQuickActionsSheetFragment$onViewCreated$1$1$1 rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new MoreQuickActionsSheetFragment$onViewCreated$1$1$1(moreQuickActionsSheetFragment);
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MoreQuickActionsSheetFragmentKt.MoreQuickActionsSheetContent(quickActionUIModelArr, (Function2) ((KFunction) rememberedValue), composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            isNotAttached.disableCollapsedState(bottomSheetDialog);
        }
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void quickActionClickHandler(QuickActionUIModel.ClickAction<? extends CustomActionType> action, ITrackableEvent trackingEvent) {
        FragmentKt.setFragmentResult(this, REQUEST_KEY, BundleKt.bundleOf(TuplesKt.to("action", action), TuplesKt.to(TRACKING_EVENT_KEY, trackingEvent)));
    }

    /* compiled from: MoreQuickActionsSheetFragment.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\t\u001a\u00020\n\"\b\b\u0001\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102 \u0010\u0011\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\n0\u0012J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0016\"\b\b\u0001\u0010\u000b*\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u00190\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/quickactions/MoreQuickActionsSheetFragment$Companion;", "", "<init>", "()V", "ACTIONS_LIST_KEY", "", "REQUEST_KEY", "ACTION_KEY", "TRACKING_EVENT_KEY", "registerQuickActionClickListener", "", "CustomActionType", "Landroid/os/Parcelable;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "newInstance", "Lcom/moneyfarm/sections/quickactions/MoreQuickActionsSheetFragment;", MoreQuickActionsSheetFragment.ACTIONS_LIST_KEY, "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <CustomActionType extends Parcelable> void registerQuickActionClickListener(FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, final Function2<? super QuickActionUIModel.ClickAction<? extends CustomActionType>, ? super ITrackableEvent, Unit> onQuickActionClick) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
            fragmentManager.setFragmentResultListener(MoreQuickActionsSheetFragment.REQUEST_KEY, lifecycleOwner, new FragmentResultListener() { // from class: com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment$Companion$$ExternalSyntheticLambda0
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str, Bundle bundle) {
                    MoreQuickActionsSheetFragment.Companion.registerQuickActionClickListener$lambda$0(Function2.this, str, bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void registerQuickActionClickListener$lambda$0(Function2 function2, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "<unused var>");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Parcelable parcelable = (Parcelable) BundleCompat.getParcelable(bundle, "action", QuickActionUIModel.ClickAction.class);
            if (parcelable != null) {
                function2.invoke(parcelable, (Parcelable) BundleCompat.getParcelable(bundle, MoreQuickActionsSheetFragment.TRACKING_EVENT_KEY, ITrackableEvent.class));
                return;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        public final <CustomActionType extends Parcelable> MoreQuickActionsSheetFragment<CustomActionType> newInstance(List<QuickActionUIModel<CustomActionType>> actions) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            MoreQuickActionsSheetFragment<CustomActionType> moreQuickActionsSheetFragment = new MoreQuickActionsSheetFragment<>(null);
            moreQuickActionsSheetFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(MoreQuickActionsSheetFragment.ACTIONS_LIST_KEY, actions.toArray(new QuickActionUIModel[0]))));
            return moreQuickActionsSheetFragment;
        }
    }

    static {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        REQUEST_KEY = uuid;
    }
}
