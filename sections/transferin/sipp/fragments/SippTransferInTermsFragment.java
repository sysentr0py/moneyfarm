package com.moneyfarm.sections.transferin.sipp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenSippTransfersTermsBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel;
import com.moneyfarm.sections.transferin.sipp.fragments.AbsSippTransferInStepFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.SelectionBaseView;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SippTransferInTermsFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\"H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInTermsFragment;", "Lcom/moneyfarm/sections/transferin/sipp/fragments/AbsSippTransferInStepFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenSippTransfersTermsBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenSippTransfersTermsBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenSippTransfersTermsBinding;)V", "mSippTransferInViewModel", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "getMSippTransferInViewModel", "()Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "mSippTransferInViewModel$delegate", "Lkotlin/Lazy;", "mSippTransferObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferSubmittedItemUI;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "checkToContinue", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SippTransferInTermsFragment extends AbsSippTransferInStepFragment {
    public ScreenSippTransfersTermsBinding binding;

    /* renamed from: mSippTransferInViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSippTransferInViewModel;
    private final Observer<LiveDataResult<List<SippTransferInViewModel.SippTransferSubmittedItemUI>>> mSippTransferObserver;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SippTransferInTermsFragment() {
        final SippTransferInTermsFragment sippTransferInTermsFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInTermsFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mSippTransferInViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SippTransferInViewModel>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInTermsFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final SippTransferInViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SippTransferInViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.mSippTransferObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInTermsFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInTermsFragment.mSippTransferObserver$lambda$1(SippTransferInTermsFragment.this, (LiveDataResult) obj);
            }
        };
    }

    /* compiled from: SippTransferInTermsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInTermsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInTermsFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SippTransferInTermsFragment newInstance() {
            return new SippTransferInTermsFragment();
        }
    }

    public final ScreenSippTransfersTermsBinding getBinding() {
        ScreenSippTransfersTermsBinding screenSippTransfersTermsBinding = this.binding;
        if (screenSippTransfersTermsBinding != null) {
            return screenSippTransfersTermsBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenSippTransfersTermsBinding screenSippTransfersTermsBinding) {
        Intrinsics.checkNotNullParameter(screenSippTransfersTermsBinding, "<set-?>");
        this.binding = screenSippTransfersTermsBinding;
    }

    private final SippTransferInViewModel getMSippTransferInViewModel() {
        return (SippTransferInViewModel) this.mSippTransferInViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mSippTransferObserver$lambda$1(SippTransferInTermsFragment sippTransferInTermsFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            sippTransferInTermsFragment.getParent().setLoading(((LiveDataResult.Loading) it).getLoading());
            return;
        }
        if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            sippTransferInTermsFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(sippTransferInTermsFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
            return;
        }
        if (!(it instanceof LiveDataResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        sippTransferInTermsFragment.getParent().setLoading(false);
        Iterable iterable = (Iterable) ((LiveDataResult.Success) it).getData();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (((SippTransferInViewModel.SippTransferSubmittedItemUI) it2.next()).getSippDocumentLink() != null) {
                    sippTransferInTermsFragment.getParent().goTo(sippTransferInTermsFragment.getParent().getPages().indexOf(AbsSippTransferInStepFragment.Page.DocumentSignWarning));
                    return;
                }
            }
        }
        sippTransferInTermsFragment.getParent().goTo(sippTransferInTermsFragment.getParent().getPages().indexOf(AbsSippTransferInStepFragment.Page.Completed));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenSippTransfersTermsBinding inflate = ScreenSippTransfersTermsBinding.inflate(getLayoutInflater(), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        ConstraintLayout root = getBinding().getRoot();
        HeaderBaseMarkdown.setTitle$default(getBinding().sippTransferTermsHeader, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17550getTransferSippSessionTermsTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(getBinding().sippTransferTermsHeader, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17549getTransferSippSessionTermsMarkdownJxLJQgU(), new MfSParam[0]), 0, null, 6, null);
        HeaderBaseMarkdown.setPaddingRes$default(getBinding().sippTransferTermsHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        getBinding().sippTransferTermsContent.setMarkdownContent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17548getTransferSippSessionTermsLegalTextMarkdownJxLJQgU(), new MfSParam[0]));
        getBinding().sippTransferTermsContent.setScrollViewHeight(Integer.valueOf(R.dimen.SippTransfersTermsViewHeight));
        getBinding().sippTransferTermsCheckbox.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17546getTransferSippSessionTermsCheckboxJxLJQgU(), new MfSParam[0]));
        getBinding().sippTransferTermsCheckbox.showCheckbox(false);
        getBinding().sippTransferTermsCheckbox.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInTermsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SippTransferInTermsFragment.onCreateView$lambda$4$lambda$2(SippTransferInTermsFragment.this, view);
            }
        });
        getBinding().sippTransferTermsCheckbox.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInTermsFragment$onCreateView$1$2
            @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
            public void onCheckedChanged(boolean checked) {
                SippTransferInTermsFragment.this.checkToContinue();
            }
        });
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            ButtonSimple.setText$default(btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17547getTransferSippSessionTermsCtaSubmitJxLJQgU(), new MfSParam[0]), false, 2, null);
        }
        ButtonSimple btnContinue2 = getParent().getBtnContinue(getParent().getView());
        if (btnContinue2 != null) {
            btnContinue2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInTermsFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SippTransferInTermsFragment.onCreateView$lambda$4$lambda$3(SippTransferInTermsFragment.this, view);
                }
            });
        }
        checkToContinue();
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4$lambda$2(SippTransferInTermsFragment sippTransferInTermsFragment, View view) {
        sippTransferInTermsFragment.getBinding().sippTransferTermsCheckbox.showCheckbox(!sippTransferInTermsFragment.getBinding().sippTransferTermsCheckbox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4$lambda$3(SippTransferInTermsFragment sippTransferInTermsFragment, View view) {
        sippTransferInTermsFragment.getMSippTransferInViewModel().submitSippTransfers();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMSippTransferInViewModel().getSubmittedTransfersLiveEvent().observe(getViewLifecycleOwner(), this.mSippTransferObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkToContinue() {
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            btnContinue.setEnabled(getBinding().sippTransferTermsCheckbox.isChecked());
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioSIPPTransferTermsAndConditions;
    }
}
