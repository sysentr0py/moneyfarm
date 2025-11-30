package com.moneyfarm.sections.account.invite;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenInviteBinding;
import com.moneyfarm.databinding.ScreenInviteQrCodeBinding;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.account.invite.InviteActivity;
import com.moneyfarm.sections.account.invite.InviteViewModel;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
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

/* compiled from: InviteActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "InviteFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InviteActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: InviteActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) InviteActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, InviteFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: InviteActivity.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteActivity$InviteFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mVM", "Lcom/moneyfarm/sections/account/invite/InviteViewModel;", "getMVM", "()Lcom/moneyfarm/sections/account/invite/InviteViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenInviteBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mLiveDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "onQrCode", "qrCode", "Landroid/graphics/Bitmap;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class InviteFragment extends MfAbsFragment {
        private ScreenInviteBinding binding;
        private final Observer<LiveDataResult<InviteViewModel.ShareData>> mLiveDataObserver;

        /* renamed from: mVM$delegate, reason: from kotlin metadata */
        private final Lazy mVM;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public InviteFragment() {
            final InviteFragment inviteFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InviteViewModel>() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.invite.InviteViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final InviteViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InviteViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$$ExternalSyntheticLambda3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    InviteActivity.InviteFragment.mLiveDataObserver$lambda$0(InviteActivity.InviteFragment.this, (LiveDataResult) obj);
                }
            };
        }

        /* compiled from: InviteActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteActivity$InviteFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/invite/InviteActivity$InviteFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final InviteFragment newInstance() {
                InviteFragment inviteFragment = new InviteFragment();
                inviteFragment.setArguments(new Bundle());
                return inviteFragment;
            }
        }

        private final InviteViewModel getMVM() {
            return (InviteViewModel) this.mVM.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.Invite;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mLiveDataObserver$lambda$0(InviteFragment inviteFragment, LiveDataResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof LiveDataResult.Loading) {
                inviteFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
                return;
            }
            if (it instanceof LiveDataResult.Success) {
                InviteViewModel.ShareData shareData = (InviteViewModel.ShareData) ((LiveDataResult.Success) it).getData();
                if (shareData instanceof InviteViewModel.ShareData.ShareLinkData) {
                    return;
                }
                if (!(shareData instanceof InviteViewModel.ShareData.ShareQrCodeData)) {
                    throw new NoWhenBranchMatchedException();
                }
                inviteFragment.onQrCode(((InviteViewModel.ShareData.ShareQrCodeData) shareData).getQrCode());
                return;
            }
            if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MfAlertUtils.INSTANCE.showError(inviteFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenInviteBinding inflate = ScreenInviteBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getMVM().getInviteTitle(), false, 2, null);
            ScreenInviteBinding screenInviteBinding = this.binding;
            if (screenInviteBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding = null;
            }
            screenInviteBinding.inviteHeroComponent.setBGRes(com.moneyfarm.designSystem.R.color.SpaceSecondaryRegular);
            ScreenInviteBinding screenInviteBinding2 = this.binding;
            if (screenInviteBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding2 = null;
            }
            screenInviteBinding2.inviteHeroComponent.setImageRes(R.drawable.ic_invite_a_friend);
            ScreenInviteBinding screenInviteBinding3 = this.binding;
            if (screenInviteBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding3 = null;
            }
            screenInviteBinding3.inviteHeroComponent.setTitle(getMVM().getInviteHeaderTitle());
            ScreenInviteBinding screenInviteBinding4 = this.binding;
            if (screenInviteBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding4 = null;
            }
            screenInviteBinding4.inviteHeroComponent.setMarkdown(getMVM().getInviteHeaderMarkdown());
            ScreenInviteBinding screenInviteBinding5 = this.binding;
            if (screenInviteBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding5 = null;
            }
            ButtonSimple buttonSimple = screenInviteBinding5.inviteCTAShareLink;
            buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple, getMVM().getInviteCtaShare(), false, 2, null);
            ButtonSimple.setIcon$default(buttonSimple, getMVM().getInviteCtaShareIcon(), null, 0, 0, 14, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InviteActivity.InviteFragment.onCreateView$lambda$2$lambda$1(InviteActivity.InviteFragment.this, view);
                }
            });
            ScreenInviteBinding screenInviteBinding6 = this.binding;
            if (screenInviteBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding6 = null;
            }
            ButtonSimple buttonSimple2 = screenInviteBinding6.inviteCTAShareQrCode;
            buttonSimple2.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple2, getMVM().getInviteCtaQrCode(), false, 2, null);
            ButtonSimple.setIcon$default(buttonSimple2, getMVM().getInviteCtaQrCodeIcon(), null, 0, 0, 14, null);
            buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InviteActivity.InviteFragment.onCreateView$lambda$4$lambda$3(InviteActivity.InviteFragment.this, view);
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$2$lambda$1(InviteFragment inviteFragment, View view) {
            InviteViewModel mvm = inviteFragment.getMVM();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mvm.onInvite(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$4$lambda$3(InviteFragment inviteFragment, View view) {
            InviteViewModel mvm = inviteFragment.getMVM();
            ScreenInviteBinding screenInviteBinding = inviteFragment.binding;
            if (screenInviteBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenInviteBinding = null;
            }
            mvm.onGenerateQrCode(screenInviteBinding.getRoot().getMeasuredWidth());
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            customizeToolbar(getToolbar());
            getMVM().getShareLiveData().observe(getViewLifecycleOwner(), this.mLiveDataObserver);
            getMVM().fetchInviteLink();
        }

        @Override // com.moneyfarm.MfAbsFragment
        public void customizeToolbar(Toolbar toolbar) {
            if (toolbar == null) {
                return;
            }
            toolbar.getMenu().clear();
            toolbar.inflateMenu(R.menu.invite_menu);
            MenuItem findItem = toolbar.getMenu().findItem(R.id.action_invite_info);
            findItem.setTitle(getMVM().getInviteRulesTitle());
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$$ExternalSyntheticLambda4
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$6;
                    customizeToolbar$lambda$6 = InviteActivity.InviteFragment.customizeToolbar$lambda$6(InviteActivity.InviteFragment.this, menuItem);
                    return customizeToolbar$lambda$6;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean customizeToolbar$lambda$6(InviteFragment inviteFragment, MenuItem menuItem) {
            if (menuItem.getItemId() != R.id.action_invite_info) {
                return false;
            }
            CommonUtils.INSTANCE.startActivityUri(inviteFragment.getContext(), Uri.parse(inviteFragment.getMVM().getInviteRulesUrl()), true);
            return true;
        }

        private final void onQrCode(Bitmap qrCode) {
            ScreenInviteQrCodeBinding inflate = ScreenInviteQrCodeBinding.inflate(LayoutInflater.from(requireContext()));
            inflate.qrCodeTitle.setText(getMVM().getInviteQrCodeTitle());
            MarkdownView.setText$default(inflate.qrCodeMarkdown, getMVM().getInviteQrCodeMarkdown(), null, null, 6, null);
            inflate.qrCodeImage.setImageBitmap(qrCode);
            ButtonSimple buttonSimple = inflate.qrCodeCloseCTA;
            buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple, getMVM().getInviteQrCodeDismiss(), false, 2, null);
            Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final BottomSheetWrapContentDialog show = new BottomSheetWrapContentDialog().show(this, root);
            inflate.qrCodeCloseCTA.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.invite.InviteActivity$InviteFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetWrapContentDialog.this.dismiss();
                }
            });
        }
    }
}
