package com.moneyfarm;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.airbnb.lottie.model.KeyPath;
import com.auth0.android.guardian.sdk.ParcelableNotification;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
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

/* compiled from: MfAbsPinActivity.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000  2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0007J\u0006\u0010\u001d\u001a\u00020\u0005J\u0010\u0010\u0004\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/MfAbsActivity;", "<init>", "()V", "skipPasscodeOnResume", "", "skipPasscodeOnResumeTimestamp", "", "mPinActivityCallback", "Lcom/moneyfarm/MfAbsPinActivity$PinActivityCallback;", "mAuthorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "getMAuthorizationViewModel", "()Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "mAuthorizationViewModel$delegate", "Lkotlin/Lazy;", "lastMfaBottomSheet", "Lcom/moneyfarm/dialogs/BottomSheetDialog;", "mfaAuthorizationObserver", "Landroidx/lifecycle/Observer;", "Lcom/auth0/android/guardian/sdk/ParcelableNotification;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setPinActivityCallback", "callback", "onActivityReturnsInForeground", "pausedAt", "skipPasscode", "extraTimeMillis", "undoSkipPasscodeOnResume", "Companion", "PinActivityCallback", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public abstract class MfAbsPinActivity extends MfAbsActivity {
    private static final long SKIP_PASSCODE_ON_RESUME_MAX_TIME = 60000;
    private BottomSheetDialog lastMfaBottomSheet;

    /* renamed from: mAuthorizationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mAuthorizationViewModel;
    private PinActivityCallback mPinActivityCallback;
    private final Observer<ParcelableNotification> mfaAuthorizationObserver;
    private boolean skipPasscodeOnResume;
    private long skipPasscodeOnResumeTimestamp;
    public static final int $stable = 8;

    /* compiled from: MfAbsPinActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/MfAbsPinActivity$PinActivityCallback;", "", "onPinActivitySkipped", "", "onPinActivityLaunch", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public interface PinActivityCallback {
        void onPinActivityLaunch();

        void onPinActivitySkipped();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MfAbsPinActivity() {
        final MfAbsPinActivity mfAbsPinActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.mAuthorizationViewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AuthorizationViewModel>() { // from class: com.moneyfarm.MfAbsPinActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.signup.AuthorizationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AuthorizationViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = objArr;
                Function0 function02 = objArr2;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
        this.mfaAuthorizationObserver = new Observer() { // from class: com.moneyfarm.MfAbsPinActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MfAbsPinActivity.mfaAuthorizationObserver$lambda$3(MfAbsPinActivity.this, (ParcelableNotification) obj);
            }
        };
    }

    public final AuthorizationViewModel getMAuthorizationViewModel() {
        return (AuthorizationViewModel) this.mAuthorizationViewModel.getValue();
    }

    public static final void mfaAuthorizationObserver$lambda$3(MfAbsPinActivity mfAbsPinActivity, final ParcelableNotification parcelableNotification) {
        if (parcelableNotification != null) {
            BottomSheetDialog bottomSheetDialog = mfAbsPinActivity.lastMfaBottomSheet;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
            BottomSheetContent style = new BottomSheetContent(mfAbsPinActivity).setAnimatedIcon(R.raw.ic_animated_bell, Integer.valueOf(com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoLightest), new LottieAnimationParam(new KeyPath("**"), com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoStrong)).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14350getMfaAuthorizationRequestTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14349getMfaAuthorizationRequestSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Location.INSTANCE, parcelableNotification.getLocation()))).setStyle(BottomSheetContent.Style.Result);
            BottomSheetDialog bottomSheetDialog2 = new BottomSheetDialog();
            FragmentManager supportFragmentManager = mfAbsPinActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog2.showEmpty(supportFragmentManager), style, null, 2, null);
            BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14348getMfaAuthorizationRequestCtaDenyJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.MfAbsPinActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MfAbsPinActivity.mfaAuthorizationObserver$lambda$3$lambda$2$lambda$0(MfAbsPinActivity.this, parcelableNotification, customView$default, view);
                }
            }, 4, null);
            BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14347getMfaAuthorizationRequestCtaAllowJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.MfAbsPinActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MfAbsPinActivity.mfaAuthorizationObserver$lambda$3$lambda$2$lambda$1(MfAbsPinActivity.this, parcelableNotification, customView$default, view);
                }
            }, 4, null);
            customView$default.setOnDismissListener(new BottomSheetDialog.OnDismissListener() { // from class: com.moneyfarm.MfAbsPinActivity$mfaAuthorizationObserver$1$1$3
                @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnDismissListener
                public void onDismiss(BottomSheetDialog dialog) {
                    AuthorizationViewModel mAuthorizationViewModel;
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    mAuthorizationViewModel = MfAbsPinActivity.this.getMAuthorizationViewModel();
                    mAuthorizationViewModel.cleanNotificationLiveData();
                }
            });
            mfAbsPinActivity.lastMfaBottomSheet = customView$default;
            mfAbsPinActivity.getMAuthorizationViewModel().clearAppNotification();
        }
    }

    public static final void mfaAuthorizationObserver$lambda$3$lambda$2$lambda$0(MfAbsPinActivity mfAbsPinActivity, ParcelableNotification parcelableNotification, BottomSheetDialog bottomSheetDialog, View view) {
        mfAbsPinActivity.getMAuthorizationViewModel().denyAuthorization(parcelableNotification);
        bottomSheetDialog.dismiss();
    }

    public static final void mfaAuthorizationObserver$lambda$3$lambda$2$lambda$1(MfAbsPinActivity mfAbsPinActivity, ParcelableNotification parcelableNotification, BottomSheetDialog bottomSheetDialog, View view) {
        mfAbsPinActivity.getMAuthorizationViewModel().allowAuthorization(parcelableNotification);
        bottomSheetDialog.dismiss();
    }

    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        undoSkipPasscodeOnResume();
        getMAuthorizationViewModel().getGuardianNotificationLiveData().observe(this, this.mfaAuthorizationObserver);
    }

    public final void setPinActivityCallback(PinActivityCallback callback) {
        this.mPinActivityCallback = callback;
    }

    public final void onActivityReturnsInForeground(long pausedAt) {
        boolean z = false;
        if (Datamanager.INSTANCE.usePin()) {
            if (skipPasscode()) {
                PinActivityCallback pinActivityCallback = this.mPinActivityCallback;
                if (pinActivityCallback != null) {
                    pinActivityCallback.onPinActivitySkipped();
                }
            } else if (Datamanager.INSTANCE.getPinDelay() == -1) {
                PinActivityCallback pinActivityCallback2 = this.mPinActivityCallback;
                if (pinActivityCallback2 != null) {
                    pinActivityCallback2.onPinActivitySkipped();
                }
            } else if (System.currentTimeMillis() > pausedAt + Datamanager.INSTANCE.getPinDelay()) {
                PinActivityCallback pinActivityCallback3 = this.mPinActivityCallback;
                if (pinActivityCallback3 != null) {
                    pinActivityCallback3.onPinActivityLaunch();
                }
                PassCodeActivity.INSTANCE.launch(getActivity(), PassCodeActivity.Mode.AppLock, false);
                z = true;
            } else {
                PinActivityCallback pinActivityCallback4 = this.mPinActivityCallback;
                if (pinActivityCallback4 != null) {
                    pinActivityCallback4.onPinActivitySkipped();
                }
            }
        } else {
            PinActivityCallback pinActivityCallback5 = this.mPinActivityCallback;
            if (pinActivityCallback5 != null) {
                pinActivityCallback5.onPinActivitySkipped();
            }
        }
        undoSkipPasscodeOnResume();
        loadConfig$app_playStoreRelease();
        if (z) {
            return;
        }
        handlePendingUri();
    }

    public final boolean skipPasscode() {
        return this.skipPasscodeOnResume && System.currentTimeMillis() < this.skipPasscodeOnResumeTimestamp + 60000;
    }

    public static /* synthetic */ void skipPasscodeOnResume$default(MfAbsPinActivity mfAbsPinActivity, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skipPasscodeOnResume");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        mfAbsPinActivity.skipPasscodeOnResume(j);
    }

    public final void skipPasscodeOnResume(long extraTimeMillis) {
        this.skipPasscodeOnResume = true;
        this.skipPasscodeOnResumeTimestamp = System.currentTimeMillis() + extraTimeMillis;
    }

    public final void undoSkipPasscodeOnResume() {
        this.skipPasscodeOnResume = false;
        this.skipPasscodeOnResumeTimestamp = 0L;
    }
}
