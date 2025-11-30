package com.moneyfarm.sections.transferin.sipp.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenSippTransfersPhysicalSignaturesBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailed;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.commons.lang3.StringUtils;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SippTransferInPhysicalSignaturesFragment.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010*\u001a\u00020+H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment;", "Lcom/moneyfarm/sections/transferin/sipp/fragments/AbsSippTransferInStepFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenSippTransfersPhysicalSignaturesBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenSippTransfersPhysicalSignaturesBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenSippTransfersPhysicalSignaturesBinding;)V", "mSippTransferInViewModel", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "getMSippTransferInViewModel", "()Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "mSippTransferInViewModel$delegate", "Lkotlin/Lazy;", "mAdapter", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment$SippTransferInAdapter;", "mSippTransferObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferSubmittedItemUI;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "mCheckPermissionObserver", "Lkotlin/Function0;", "", "mOpenPdfObserver", "Landroid/net/Uri;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Companion", "SippTransferInAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SippTransferInPhysicalSignaturesFragment extends AbsSippTransferInStepFragment {
    public ScreenSippTransfersPhysicalSignaturesBinding binding;
    private final SippTransferInAdapter mAdapter;
    private final Observer<Function0<Unit>> mCheckPermissionObserver;
    private final Observer<LiveDataResult<Uri>> mOpenPdfObserver;

    /* renamed from: mSippTransferInViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSippTransferInViewModel;
    private final Observer<LiveDataResult<List<SippTransferInViewModel.SippTransferSubmittedItemUI>>> mSippTransferObserver;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SippTransferInPhysicalSignaturesFragment() {
        final SippTransferInPhysicalSignaturesFragment sippTransferInPhysicalSignaturesFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mSippTransferInViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SippTransferInViewModel>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$special$$inlined$activityViewModel$default$2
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
        this.mAdapter = new SippTransferInAdapter();
        this.mSippTransferObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInPhysicalSignaturesFragment.mSippTransferObserver$lambda$1(SippTransferInPhysicalSignaturesFragment.this, (LiveDataResult) obj);
            }
        };
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SippTransferInPhysicalSignaturesFragment.requestPermissionLauncher$lambda$2(SippTransferInPhysicalSignaturesFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
        this.mCheckPermissionObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInPhysicalSignaturesFragment.mCheckPermissionObserver$lambda$3(SippTransferInPhysicalSignaturesFragment.this, (Function0) obj);
            }
        };
        this.mOpenPdfObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInPhysicalSignaturesFragment.mOpenPdfObserver$lambda$5(SippTransferInPhysicalSignaturesFragment.this, (LiveDataResult) obj);
            }
        };
    }

    /* compiled from: SippTransferInPhysicalSignaturesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SippTransferInPhysicalSignaturesFragment newInstance() {
            return new SippTransferInPhysicalSignaturesFragment();
        }
    }

    public final ScreenSippTransfersPhysicalSignaturesBinding getBinding() {
        ScreenSippTransfersPhysicalSignaturesBinding screenSippTransfersPhysicalSignaturesBinding = this.binding;
        if (screenSippTransfersPhysicalSignaturesBinding != null) {
            return screenSippTransfersPhysicalSignaturesBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenSippTransfersPhysicalSignaturesBinding screenSippTransfersPhysicalSignaturesBinding) {
        Intrinsics.checkNotNullParameter(screenSippTransfersPhysicalSignaturesBinding, "<set-?>");
        this.binding = screenSippTransfersPhysicalSignaturesBinding;
    }

    private final SippTransferInViewModel getMSippTransferInViewModel() {
        return (SippTransferInViewModel) this.mSippTransferInViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mSippTransferObserver$lambda$1(SippTransferInPhysicalSignaturesFragment sippTransferInPhysicalSignaturesFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            sippTransferInPhysicalSignaturesFragment.getParent().setLoading(true);
            return;
        }
        if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            sippTransferInPhysicalSignaturesFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(sippTransferInPhysicalSignaturesFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
            return;
        }
        if (!(it instanceof LiveDataResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        sippTransferInPhysicalSignaturesFragment.getParent().setLoading(false);
        SippTransferInAdapter sippTransferInAdapter = sippTransferInPhysicalSignaturesFragment.mAdapter;
        Iterable iterable = (Iterable) ((LiveDataResult.Success) it).getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((SippTransferInViewModel.SippTransferSubmittedItemUI) obj).getSippDocumentLink() != null) {
                arrayList.add(obj);
            }
        }
        sippTransferInAdapter.setItems(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$2(SippTransferInPhysicalSignaturesFragment sippTransferInPhysicalSignaturesFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            Function0<Unit> value = sippTransferInPhysicalSignaturesFragment.getMSippTransferInViewModel().getCheckStoragePermissionLiveData().getValue();
            if (value != null) {
                value.invoke();
                return;
            }
            return;
        }
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context requireContext = sippTransferInPhysicalSignaturesFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        companion.showRationaleForWriteExternalStorage(requireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mCheckPermissionObserver$lambda$3(SippTransferInPhysicalSignaturesFragment sippTransferInPhysicalSignaturesFragment, Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context requireContext = sippTransferInPhysicalSignaturesFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (companion.canWriteExternalStorage(requireContext)) {
            callback.invoke();
        } else {
            PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(sippTransferInPhysicalSignaturesFragment.getActivity(), sippTransferInPhysicalSignaturesFragment.requestPermissionLauncher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mOpenPdfObserver$lambda$5(SippTransferInPhysicalSignaturesFragment sippTransferInPhysicalSignaturesFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            sippTransferInPhysicalSignaturesFragment.getParent().setLoading(((LiveDataResult.Loading) it).getLoading());
            return;
        }
        if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            sippTransferInPhysicalSignaturesFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(sippTransferInPhysicalSignaturesFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        } else {
            if (!(it instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            Uri uri = (Uri) ((LiveDataResult.Success) it).getData();
            if (uri != null) {
                CommonUtils.INSTANCE.startActivityPDF(sippTransferInPhysicalSignaturesFragment.getActivity(), uri);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenSippTransfersPhysicalSignaturesBinding inflate = ScreenSippTransfersPhysicalSignaturesBinding.inflate(getLayoutInflater(), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        LinearLayout root = getBinding().getRoot();
        getBinding().sippTransfersPhysicalSignatures.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        getBinding().sippTransfersPhysicalSignatures.setAdapter(this.mAdapter);
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            ButtonSimple.setText$default(btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17525getTransferSippSessionPhysicalSignatureCtaContinueJxLJQgU(), new MfSParam[0]), false, 2, null);
        }
        ButtonSimple btnContinue2 = getParent().getBtnContinue(getParent().getView());
        if (btnContinue2 != null) {
            btnContinue2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SippTransferInPhysicalSignaturesFragment.onCreateView$lambda$7$lambda$6(SippTransferInPhysicalSignaturesFragment.this, view);
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$7$lambda$6(SippTransferInPhysicalSignaturesFragment sippTransferInPhysicalSignaturesFragment, View view) {
        sippTransferInPhysicalSignaturesFragment.getParent().goNext();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMSippTransferInViewModel().getSubmittedTransfersLiveEvent().observe(getViewLifecycleOwner(), this.mSippTransferObserver);
        getMSippTransferInViewModel().getCheckStoragePermissionLiveData().observe(getViewLifecycleOwner(), this.mCheckPermissionObserver);
        getMSippTransferInViewModel().getOpenPdfUriLiveEvent().observe(getViewLifecycleOwner(), this.mOpenPdfObserver);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SippTransferInPhysicalSignaturesFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0016\u001a\u00020\rH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment$SippTransferInAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "mItems", "", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferSubmittedItemUI;", "setItems", "", "items", "", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItem", "getItemCount", "Companion", "HeaderViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SippTransferInAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final int HEADER_VIEW_TYPE = 0;
        public static final int TRANSFER_VIEW_TYPE = 1;
        private final List<SippTransferInViewModel.SippTransferSubmittedItemUI> mItems = new ArrayList();

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return position == 0 ? 0 : 1;
        }

        public final void setItems(List<SippTransferInViewModel.SippTransferSubmittedItemUI> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.mItems.clear();
            this.mItems.addAll(items);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new HeaderViewHolder(this, new HeaderSimpleMarkdown(context, null, 0, 6, null));
            }
            if (viewType == 1) {
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new ViewHolderCellSelectionDetailed(new CellSelectionDetailed(context2));
            }
            throw new IllegalStateException("");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            ViewHolderCellSelectionDetailed viewHolderCellSelectionDetailed = holder instanceof ViewHolderCellSelectionDetailed ? (ViewHolderCellSelectionDetailed) holder : null;
            if (viewHolderCellSelectionDetailed != null) {
                final SippTransferInViewModel.SippTransferSubmittedItemUI item = getItem(position);
                viewHolderCellSelectionDetailed.setItem(new FormCellSelectionDetailed() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInPhysicalSignaturesFragment$SippTransferInAdapter$onBindViewHolder$1$1
                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    /* renamed from: checked */
                    public boolean getAccepted() {
                        return super.getAccepted();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    /* renamed from: enabled */
                    public boolean get$enabled() {
                        return super.get$enabled();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public CharSequence getBadge() {
                        return super.getBadge();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    /* renamed from: getHeader */
                    public CharSequence get$header() {
                        return super.get$header();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelection
                    /* renamed from: getIcon */
                    public int get$icon() {
                        return super.get$icon();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public SelectionBaseView.Style getSelectionViewStyle() {
                        return super.getSelectionViewStyle();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
                    /* renamed from: getType */
                    public CellSelectionType mo20870getType() {
                        return super.mo20870getType();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelection
                    public CharSequence[] searchIn() {
                        return super.searchIn();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public boolean showCheckbox() {
                        return super.showCheckbox();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public boolean showChevronDown() {
                        return super.showChevronDown();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public boolean showChevronRight() {
                        return super.showChevronRight();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public boolean showRadioButton() {
                        return super.showRadioButton();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    /* renamed from: getText */
                    public String get$text() {
                        return SippTransferInViewModel.SippTransferSubmittedItemUI.this.getProviderName();
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public String getFooter() {
                        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17527getTransferSippSessionPhysicalSignatureItemCaptionJxLJQgU(), new MfSParam[0]);
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public HugeIcons stateIcon() {
                        return HugeIcons.INSTANCE.getIcon("file-import");
                    }

                    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
                    public Function0<Unit> onClick() {
                        return SippTransferInViewModel.SippTransferSubmittedItemUI.this.getOnClickEvent();
                    }
                });
            }
        }

        private final SippTransferInViewModel.SippTransferSubmittedItemUI getItem(int position) {
            return this.mItems.get(position - 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.mItems.size() + 1;
        }

        /* compiled from: SippTransferInPhysicalSignaturesFragment.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment$SippTransferInAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "headerSimpleMarkdown", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "<init>", "(Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInPhysicalSignaturesFragment$SippTransferInAdapter;Lcom/moneyfarm/ui/HeaderSimpleMarkdown;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public final class HeaderViewHolder extends RecyclerView.ViewHolder {
            final /* synthetic */ SippTransferInAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HeaderViewHolder(SippTransferInAdapter sippTransferInAdapter, HeaderSimpleMarkdown headerSimpleMarkdown) {
                super(headerSimpleMarkdown);
                String str;
                Intrinsics.checkNotNullParameter(headerSimpleMarkdown, "headerSimpleMarkdown");
                this.this$0 = sippTransferInAdapter;
                HeaderSimpleMarkdown headerSimpleMarkdown2 = headerSimpleMarkdown;
                HeaderBaseMarkdown.setPaddingRes$default(headerSimpleMarkdown2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
                HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17529getTransferSippSessionPhysicalSignatureTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17528getTransferSippSessionPhysicalSignatureMarkdownJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17526x5b9c889c(), new MfSParam[0]);
                if (m12700smithersCeaDx_A.length() > 0) {
                    str = StringUtils.LF;
                } else {
                    str = m12700smithersCeaDx_A2;
                }
                HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown2, str, 0, null, 6, null);
            }
        }
    }
}
