package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.moneyfarm.R;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellNotification;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PipCreationFeedbackComponent.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020+H\u0016RM\u0010\r\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000e0\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010$\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010!\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PipCreationFeedbackComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "Lcom/moneyfarm/sections/wizard/components/ActionInvoker;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "mInvokeAction", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "getMInvokeAction", "()Lkotlin/jvm/functions/Function1;", "setMInvokeAction", "(Lkotlin/jvm/functions/Function1;)V", "mUIObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI;", "mNavigationObserver", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "mNotification", "Lcom/moneyfarm/ui/CellNotification;", "getMNotification$annotations", "()V", "getMNotification", "()Lcom/moneyfarm/ui/CellNotification;", "mButton", "Lcom/moneyfarm/ui/ButtonSimple;", "getMButton$annotations", "getMButton", "()Lcom/moneyfarm/ui/ButtonSimple;", "setupComponent", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PipCreationFeedbackComponent extends AbsComponent implements ActionInvoker {
    public static final int $stable = 8;
    private final ButtonSimple mButton;
    private Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> mInvokeAction;
    private final Observer<AppRoute.RouteTo> mNavigationObserver;
    private final CellNotification mNotification;
    private final Observer<VMPipCreationFeedback.PipCreationFeedbackUI> mUIObserver;

    public static /* synthetic */ void getMButton$annotations() {
    }

    public static /* synthetic */ void getMNotification$annotations() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PipCreationFeedbackComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, AppRouter appRouter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate, appRouter);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PipCreationFeedbackComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, final AppRouter appRouter) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mInvokeAction = new Function1() { // from class: com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mInvokeAction$lambda$0;
                mInvokeAction$lambda$0 = PipCreationFeedbackComponent.mInvokeAction$lambda$0((Pair) obj);
                return mInvokeAction$lambda$0;
            }
        };
        this.mUIObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PipCreationFeedbackComponent.mUIObserver$lambda$3(PipCreationFeedbackComponent.this, (VMPipCreationFeedback.PipCreationFeedbackUI) obj);
            }
        };
        this.mNavigationObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PipCreationFeedbackComponent.mNavigationObserver$lambda$6(PipCreationFeedbackComponent.this, appRouter, (AppRoute.RouteTo) obj);
            }
        };
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellNotification cellNotification = new CellNotification(context);
        this.mNotification = cellNotification;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context2, null, 0, 6, null);
        this.mButton = buttonSimple;
        this.itemView.setId(R.id.wizard_pip_creation_feedback_component);
        binding.contentWrapper.addView(cellNotification);
        binding.contentWrapper.addView(buttonSimple);
        buttonSimple.setMarginRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        buttonSimple.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mInvokeAction$lambda$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.ActionInvoker
    public Function1<Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> getMInvokeAction() {
        return this.mInvokeAction;
    }

    @Override // com.moneyfarm.sections.wizard.components.ActionInvoker
    public void setMInvokeAction(Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.mInvokeAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mUIObserver$lambda$3(PipCreationFeedbackComponent pipCreationFeedbackComponent, VMPipCreationFeedback.PipCreationFeedbackUI it) {
        int i;
        Intrinsics.checkNotNullParameter(it, "it");
        CellNotification cellNotification = pipCreationFeedbackComponent.mNotification;
        cellNotification.setStyle(it.getNotificationType());
        cellNotification.setText(it.getNotificationLabel());
        ButtonSimple buttonSimple = pipCreationFeedbackComponent.mButton;
        if (it.getButtonLabel() != null) {
            i = 0;
            ButtonSimple.setText$default(buttonSimple, it.getButtonLabel(), false, 2, null);
            buttonSimple.setOnClickListener(it.getButtonListener());
        } else {
            i = 8;
        }
        buttonSimple.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mNavigationObserver$lambda$6(final PipCreationFeedbackComponent pipCreationFeedbackComponent, final AppRouter appRouter, final AppRoute.RouteTo route) {
        Intrinsics.checkNotNullParameter(route, "route");
        pipCreationFeedbackComponent.getParent().updateMe(null, new Function1() { // from class: com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mNavigationObserver$lambda$6$lambda$5;
                mNavigationObserver$lambda$6$lambda$5 = PipCreationFeedbackComponent.mNavigationObserver$lambda$6$lambda$5(AppRouter.this, pipCreationFeedbackComponent, route, (UserEntity) obj);
                return mNavigationObserver$lambda$6$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mNavigationObserver$lambda$6$lambda$5(AppRouter appRouter, PipCreationFeedbackComponent pipCreationFeedbackComponent, AppRoute.RouteTo routeTo, UserEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppRouter.navigateTo$default(appRouter, pipCreationFeedbackComponent.itemView.getContext(), routeTo, false, 4, null);
        FragmentActivity pageActivity = pipCreationFeedbackComponent.getParent().getPageActivity();
        if (pageActivity != null && !isNotAttached.isNotAttached(pageActivity)) {
            pageActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public final CellNotification getMNotification() {
        return this.mNotification;
    }

    public final ButtonSimple getMButton() {
        return this.mButton;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPipCreationFeedback) {
            VMPipCreationFeedback vMPipCreationFeedback = (VMPipCreationFeedback) component;
            vMPipCreationFeedback.getUiLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mUIObserver);
            vMPipCreationFeedback.getNavigationLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mNavigationObserver);
            vMPipCreationFeedback.getInvokeActionLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), new PipCreationFeedbackComponent$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = PipCreationFeedbackComponent.setupComponent$lambda$10(VMComponent.this, this, (String) obj);
                    return unit;
                }
            }));
            vMPipCreationFeedback.poll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$10(VMComponent vMComponent, PipCreationFeedbackComponent pipCreationFeedbackComponent, String str) {
        Object obj;
        Iterator<T> it = vMComponent.getManager().getActions().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((WizardAction) ((Pair) obj).getFirst()).getId(), str)) {
                break;
            }
        }
        Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> pair = (Pair) obj;
        if (pair != null) {
            pipCreationFeedbackComponent.getMInvokeAction().invoke(pair);
        }
        return Unit.INSTANCE;
    }
}
