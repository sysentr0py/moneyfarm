package com.moneyfarm.sections.mfa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.navigation.compose.DialogNavigator;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.databinding.ScreenMfaMethodsBottomSheetBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.mfa.MFAMethodsViewModel;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: MFAMethodsBottomSheet.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0002J&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0002J\u0010\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00060\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsBottomSheet;", "Lorg/koin/core/component/KoinComponent;", "getFragment", "Lkotlin/Function0;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "mfaAuthenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/util/List;)V", "setUniconsIcon", "", "Lcom/moneyfarm/ui/SelectionDetailedView;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "mVM", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel;", "getMVM", "()Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "mBinding", "Lcom/moneyfarm/databinding/ScreenMfaMethodsBottomSheetBinding;", "mEntriesLiveDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MethodData;", "setup", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "getContentView", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", DialogNavigator.NAME, "Lcom/moneyfarm/dialogs/BottomSheetWrapContentDialog;", "show", "currentAuthenticator", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MFAMethodsBottomSheet implements KoinComponent {
    public static final int $stable = 8;
    private final Function0<AbsMFAFragment> getFragment;
    private ScreenMfaMethodsBottomSheetBinding mBinding;
    private final Observer<LiveDataResult<List<MFAMethodsViewModel.MethodData>>> mEntriesLiveDataObserver;

    /* renamed from: mVM$delegate, reason: from kotlin metadata */
    private final Lazy mVM;
    private final List<Auth0Authenticator> mfaAuthenticators;

    /* JADX WARN: Multi-variable type inference failed */
    public MFAMethodsBottomSheet(Function0<? extends AbsMFAFragment> getFragment, List<Auth0Authenticator> mfaAuthenticators) {
        Intrinsics.checkNotNullParameter(getFragment, "getFragment");
        Intrinsics.checkNotNullParameter(mfaAuthenticators, "mfaAuthenticators");
        this.getFragment = getFragment;
        this.mfaAuthenticators = mfaAuthenticators;
        final MFAMethodsBottomSheet mFAMethodsBottomSheet = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mVM = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<MFAMethodsViewModel>() { // from class: com.moneyfarm.sections.mfa.MFAMethodsBottomSheet$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.moneyfarm.sections.mfa.MFAMethodsViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final MFAMethodsViewModel invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(MFAMethodsViewModel.class), qualifier2, function0);
            }
        });
        this.mEntriesLiveDataObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.MFAMethodsBottomSheet$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MFAMethodsBottomSheet.mEntriesLiveDataObserver$lambda$0(MFAMethodsBottomSheet.this, (LiveDataResult) obj);
            }
        };
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final void setUniconsIcon(SelectionDetailedView selectionDetailedView, IconInterface iconInterface) {
        SelectionBaseView.setUniconsIcon$default(selectionDetailedView, iconInterface, 20, 0, R.color.AccentBasePrimaryRegular, null, 16, null);
    }

    private final MFAMethodsViewModel getMVM() {
        return (MFAMethodsViewModel) this.mVM.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mEntriesLiveDataObserver$lambda$0(MFAMethodsBottomSheet mFAMethodsBottomSheet, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            mFAMethodsBottomSheet.setup((List) ((LiveDataResult.Success) it).getData());
        } else {
            if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MfAlertUtils.INSTANCE.showError(mFAMethodsBottomSheet.getFragment.invoke().getContext(), MfErrorEntity.EmptyError.INSTANCE);
        }
    }

    private final void setup(List<MFAMethodsViewModel.MethodData> entries) {
        BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        FragmentManager childFragmentManager = this.getFragment.invoke().getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Context requireContext = this.getFragment.invoke().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        bottomSheetWrapContentDialog.show(childFragmentManager, getContentView(requireContext, bottomSheetWrapContentDialog, entries));
    }

    private final LinearLayout getContentView(Context context, final BottomSheetWrapContentDialog dialog, List<MFAMethodsViewModel.MethodData> entries) {
        ScreenMfaMethodsBottomSheetBinding inflate = ScreenMfaMethodsBottomSheetBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNull(inflate);
        this.mBinding = inflate;
        ScreenMfaMethodsBottomSheetBinding screenMfaMethodsBottomSheetBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            inflate = null;
        }
        TextView mfaMethodsTitle = inflate.mfaMethodsTitle;
        Intrinsics.checkNotNullExpressionValue(mfaMethodsTitle, "mfaMethodsTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(mfaMethodsTitle, getMVM().getTitle());
        ScreenMfaMethodsBottomSheetBinding screenMfaMethodsBottomSheetBinding2 = this.mBinding;
        if (screenMfaMethodsBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            screenMfaMethodsBottomSheetBinding2 = null;
        }
        MarkdownView mfaMethodsCaption = screenMfaMethodsBottomSheetBinding2.mfaMethodsCaption;
        Intrinsics.checkNotNullExpressionValue(mfaMethodsCaption, "mfaMethodsCaption");
        DSExtensionsKt.setTextAndHideIfEmpty(mfaMethodsCaption, getMVM().getCaption());
        ScreenMfaMethodsBottomSheetBinding screenMfaMethodsBottomSheetBinding3 = this.mBinding;
        if (screenMfaMethodsBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            screenMfaMethodsBottomSheetBinding3 = null;
        }
        screenMfaMethodsBottomSheetBinding3.mfaMethodsEntries.removeAllViews();
        ScreenMfaMethodsBottomSheetBinding screenMfaMethodsBottomSheetBinding4 = this.mBinding;
        if (screenMfaMethodsBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            screenMfaMethodsBottomSheetBinding4 = null;
        }
        LinearLayout linearLayout = screenMfaMethodsBottomSheetBinding4.mfaMethodsEntries;
        for (final MFAMethodsViewModel.MethodData methodData : entries) {
            SelectionDetailedView selectionDetailedView = new SelectionDetailedView(context, null, 0, 6, null);
            SelectionDetailedView.setText$default(selectionDetailedView, methodData.getLabel(), null, null, 6, null);
            setUniconsIcon(selectionDetailedView, methodData.getIcon());
            SelectionBaseView.showChevron$default(selectionDetailedView, false, 1, null);
            selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.MFAMethodsBottomSheet$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MFAMethodsBottomSheet.getContentView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(BottomSheetWrapContentDialog.this, methodData, this, view);
                }
            });
            linearLayout.addView(selectionDetailedView);
        }
        ScreenMfaMethodsBottomSheetBinding screenMfaMethodsBottomSheetBinding5 = this.mBinding;
        if (screenMfaMethodsBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            screenMfaMethodsBottomSheetBinding = screenMfaMethodsBottomSheetBinding5;
        }
        LinearLayout root = screenMfaMethodsBottomSheetBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "let(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getContentView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, MFAMethodsViewModel.MethodData methodData, MFAMethodsBottomSheet mFAMethodsBottomSheet, View view) {
        bottomSheetWrapContentDialog.dismiss();
        methodData.onClick(mFAMethodsBottomSheet.getFragment.invoke());
    }

    public final void show(Auth0Authenticator currentAuthenticator) {
        getMVM().getEntriesLiveData().observe(this.getFragment.invoke().getViewLifecycleOwner(), this.mEntriesLiveDataObserver);
        getMVM().setupAuthenticators(currentAuthenticator, this.mfaAuthenticators);
    }
}
