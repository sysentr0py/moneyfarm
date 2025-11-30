package com.moneyfarm.sections.mfa;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.compose.DialogNavigator;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentBottomSheetOtpDialogBinding;
import com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.ui.HeaderSimple;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: BottomSheetOTPDialog.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"H\u0002J\n\u0010#\u001a\u0004\u0018\u00010\u001cH\u0014J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0018H\u0016J\u000e\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/mfa/BottomSheetOTPDialog;", "Lcom/moneyfarm/dialogs/AbsBottomSheetFullScreenDialogFragment;", "<init>", "()V", "mSettingViewModel", "Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "getMSettingViewModel", "()Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "mSettingViewModel$delegate", "Lkotlin/Lazy;", "mHandler", "Landroid/os/Handler;", "binding", "Lcom/moneyfarm/databinding/UiComponentBottomSheetOtpDialogBinding;", "mPollingRunnable", "Ljava/lang/Runnable;", "checkAfter", "", "delay", "", "otpObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$OTP;", "onInflateView", "Landroid/view/View;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "onStart", "onStop", "setupUI", "copyOtpToClipboard", "text", "", "getCustomViewContainer", "onCreateBottomSheet", DialogNavigator.NAME, "Landroid/app/Dialog;", "view", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BottomSheetOTPDialog extends AbsBottomSheetFullScreenDialogFragment {
    public static final int $stable = 8;
    private UiComponentBottomSheetOtpDialogBinding binding;
    private final Handler mHandler;
    private final Runnable mPollingRunnable;

    /* renamed from: mSettingViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSettingViewModel;
    private final Observer<SettingsViewModel.OTP> otpObserver;

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    /* renamed from: getCustomViewContainer */
    protected ViewGroup getMCustomViewContainer() {
        return null;
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    public void onCreateBottomSheet(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public BottomSheetOTPDialog() {
        final BottomSheetOTPDialog bottomSheetOTPDialog = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mSettingViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SettingsViewModel>() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.security.SettingsViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final SettingsViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mPollingRunnable = new Runnable() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                BottomSheetOTPDialog.mPollingRunnable$lambda$0(BottomSheetOTPDialog.this);
            }
        };
        this.otpObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BottomSheetOTPDialog.otpObserver$lambda$2(BottomSheetOTPDialog.this, (SettingsViewModel.OTP) obj);
            }
        };
    }

    private final SettingsViewModel getMSettingViewModel() {
        return (SettingsViewModel) this.mSettingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mPollingRunnable$lambda$0(BottomSheetOTPDialog bottomSheetOTPDialog) {
        bottomSheetOTPDialog.getMSettingViewModel().refreshOTP();
        bottomSheetOTPDialog.checkAfter(1000L);
    }

    private final void checkAfter(long delay) {
        this.mHandler.postDelayed(this.mPollingRunnable, delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void otpObserver$lambda$2(BottomSheetOTPDialog bottomSheetOTPDialog, SettingsViewModel.OTP otp) {
        if (otp != null) {
            UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding = bottomSheetOTPDialog.binding;
            UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding2 = null;
            if (uiComponentBottomSheetOtpDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentBottomSheetOtpDialogBinding = null;
            }
            uiComponentBottomSheetOtpDialogBinding.otpValue.setText(otp.getOtp());
            UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding3 = bottomSheetOTPDialog.binding;
            if (uiComponentBottomSheetOtpDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentBottomSheetOtpDialogBinding3 = null;
            }
            uiComponentBottomSheetOtpDialogBinding3.timeLeft.setText(otp.getTimeLeft());
            UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding4 = bottomSheetOTPDialog.binding;
            if (uiComponentBottomSheetOtpDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentBottomSheetOtpDialogBinding2 = uiComponentBottomSheetOtpDialogBinding4;
            }
            uiComponentBottomSheetOtpDialogBinding2.timeLeftProgress.setProgress(otp.getProgress());
        }
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    protected View onInflateView(Context context, ViewGroup parent) {
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding = null;
        UiComponentBottomSheetOtpDialogBinding inflate = UiComponentBottomSheetOtpDialogBinding.inflate(LayoutInflater.from(context), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentBottomSheetOtpDialogBinding = inflate;
        }
        RelativeLayout root = uiComponentBottomSheetOtpDialogBinding.getRoot();
        setupUI();
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getMSettingViewModel().getOtpLiveData().observe(this, this.otpObserver);
        checkAfter(0L);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mHandler.removeCallbacks(this.mPollingRunnable);
    }

    private final void setupUI() {
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding = this.binding;
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding2 = null;
        if (uiComponentBottomSheetOtpDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentBottomSheetOtpDialogBinding = null;
        }
        HeaderSimple headerSimple = uiComponentBottomSheetOtpDialogBinding.header;
        HeaderSimple.setTitle$default(headerSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14428getMfaOtpHeaderTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
        headerSimple.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        HeaderSimple.setCaption$default(headerSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14427getMfaOtpHeaderDescriptionJxLJQgU(), new MfSParam[0]), 0, 2, null);
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding3 = this.binding;
        if (uiComponentBottomSheetOtpDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentBottomSheetOtpDialogBinding3 = null;
        }
        Toolbar toolbar = uiComponentBottomSheetOtpDialogBinding3.toolbar;
        toolbar.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14430getMfaOtpTitleJxLJQgU(), new MfSParam[0]));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetOTPDialog.this.dismiss();
            }
        });
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding4 = this.binding;
        if (uiComponentBottomSheetOtpDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentBottomSheetOtpDialogBinding4 = null;
        }
        uiComponentBottomSheetOtpDialogBinding4.copiedOtpHint.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14426getMfaOtpCopiedJxLJQgU(), new MfSParam[0]));
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding5 = this.binding;
        if (uiComponentBottomSheetOtpDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentBottomSheetOtpDialogBinding5 = null;
        }
        uiComponentBottomSheetOtpDialogBinding5.otpHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14429getMfaOtpLabelJxLJQgU(), new MfSParam[0]));
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding6 = this.binding;
        if (uiComponentBottomSheetOtpDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentBottomSheetOtpDialogBinding2 = uiComponentBottomSheetOtpDialogBinding6;
        }
        TextView textView = uiComponentBottomSheetOtpDialogBinding2.otpValue;
        Intrinsics.checkNotNull(textView);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DSExtensionsKt.setTextColorSelector(textView, DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.TextLabelRegular));
        textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean z;
                z = BottomSheetOTPDialog.setupUI$lambda$8$lambda$7(BottomSheetOTPDialog.this, view);
                return z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupUI$lambda$8$lambda$7(BottomSheetOTPDialog bottomSheetOTPDialog, View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        CharSequence text = ((TextView) view).getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        bottomSheetOTPDialog.copyOtpToClipboard(text);
        return false;
    }

    private final void copyOtpToClipboard(CharSequence text) {
        Object systemService = requireContext().getSystemService("clipboard");
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding = null;
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        ClipData newPlainText = ClipData.newPlainText("otp-copied", text);
        if (clipboardManager == null || newPlainText == null) {
            return;
        }
        clipboardManager.setPrimaryClip(newPlainText);
        UiComponentBottomSheetOtpDialogBinding uiComponentBottomSheetOtpDialogBinding2 = this.binding;
        if (uiComponentBottomSheetOtpDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentBottomSheetOtpDialogBinding = uiComponentBottomSheetOtpDialogBinding2;
        }
        final TextView textView = uiComponentBottomSheetOtpDialogBinding.copiedOtpHint;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        textView.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.mfa.BottomSheetOTPDialog$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                BottomSheetOTPDialog.copyOtpToClipboard$lambda$10$lambda$9(textView);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyOtpToClipboard$lambda$10$lambda$9(TextView textView) {
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
    }

    public final void show(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        show(fragmentManager, "BottomSheetTOTPDialog");
    }
}
