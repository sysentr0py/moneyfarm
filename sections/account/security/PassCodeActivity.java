package com.moneyfarm.sections.account.security;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.CycleInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.databinding.ScreenPasscodeBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.login.LoginActivity;
import com.moneyfarm.sections.mfa.MFAActivity;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.HeaderSimple;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PassCodeActivity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0003\u0011\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\r\u0010\f\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\rJ\b\u0010\u000e\u001a\u00020\u0007H\u0014J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "mFragment", "Lcom/moneyfarm/sections/account/security/PassCodeActivity$PassCodeFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "persistentState", "Landroid/os/PersistableBundle;", "create", "create$app_playStoreRelease", "onPause", "onUpdateCopies", "handlePendingUri", "Companion", "Mode", "PassCodeFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PassCodeActivity extends MfAbsUnsignedActivity {
    private static final long IN_ANIM_DURATION = 250;
    private static final long OUT_ANIM_DURATION = 100;
    private static final String PARAM_LAUNCH_DASHBOARD_ON_LOGIN = "PARAM_LAUNCH_DASHBOARD_ON_LOGIN";
    private static final String PARAM_MODE = "PARAM_MODE";
    private PassCodeFragment mFragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Mode[] appLockModes = {Mode.AppLock, Mode.AppLockForcePin};

    @Override // com.moneyfarm.MfAbsActivity
    public void handlePendingUri() {
    }

    /* compiled from: PassCodeActivity.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000e\u001a\u00020\u000f*\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\"\u0010\u0014\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u000fJ$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeActivity$Companion;", "", "<init>", "()V", "OUT_ANIM_DURATION", "", "IN_ANIM_DURATION", PassCodeActivity.PARAM_MODE, "", PassCodeActivity.PARAM_LAUNCH_DASHBOARD_ON_LOGIN, "appLockModes", "", "Lcom/moneyfarm/sections/account/security/PassCodeActivity$Mode;", "[Lcom/moneyfarm/sections/account/security/PassCodeActivity$Mode;", "isAppLock", "", "launchInNewTask", "", "context", "Landroid/content/Context;", "launch", "mode", "launchDashboardOnLogin", "launchForResult", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isAppLock(Mode mode) {
            return ArraysKt.contains(PassCodeActivity.appLockModes, mode);
        }

        public final void launchInNewTask(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) PassCodeActivity.class).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(32768).putExtra(PassCodeActivity.PARAM_MODE, Mode.AppLock.ordinal()).putExtra(PassCodeActivity.PARAM_LAUNCH_DASHBOARD_ON_LOGIN, true));
            }
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, Mode mode, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            companion.launch(context, mode, z);
        }

        public final void launch(Context context, Mode mode, boolean launchDashboardOnLogin) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (context instanceof MfApplication) {
                launchInNewTask(context);
            } else if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) PassCodeActivity.class).putExtra(PassCodeActivity.PARAM_MODE, mode.ordinal()).putExtra(PassCodeActivity.PARAM_LAUNCH_DASHBOARD_ON_LOGIN, launchDashboardOnLogin));
            }
        }

        public final void launchForResult(Fragment r3, ActivityResultLauncher<Intent> resultLauncher, Mode mode) {
            Intrinsics.checkNotNullParameter(r3, "fragment");
            Intrinsics.checkNotNullParameter(resultLauncher, "resultLauncher");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intent putExtra = new Intent(r3.getActivity(), (Class<?>) PassCodeActivity.class).putExtra(PassCodeActivity.PARAM_MODE, mode.ordinal());
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            resultLauncher.launch(putExtra);
        }
    }

    /* compiled from: PassCodeActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeActivity$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "AppLock", "AppLockForcePin", "RequestPin", "SetPin", "ChangePin", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Mode extends Enum<Mode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode AppLock = new Mode("AppLock", 0);
        public static final Mode AppLockForcePin = new Mode("AppLockForcePin", 1);
        public static final Mode RequestPin = new Mode("RequestPin", 2);
        public static final Mode SetPin = new Mode("SetPin", 3);
        public static final Mode ChangePin = new Mode("ChangePin", 4);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{AppLock, AppLockForcePin, RequestPin, SetPin, ChangePin};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Mode(String str, int i) {
            super(str, i);
        }
    }

    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        create$app_playStoreRelease();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
        create$app_playStoreRelease();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit create$lambda$0;
                create$lambda$0 = PassCodeActivity.create$lambda$0(PassCodeActivity.this, (OnBackPressedCallback) obj);
                return create$lambda$0;
            }
        });
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction(...)");
        PassCodeFragment newInstance$app_playStoreRelease = PassCodeFragment.INSTANCE.newInstance$app_playStoreRelease(getIntent().getIntExtra(PARAM_MODE, Mode.AppLock.ordinal()), getIntent().getBooleanExtra(PARAM_LAUNCH_DASHBOARD_ON_LOGIN, true));
        this.mFragment = newInstance$app_playStoreRelease;
        beginTransaction.replace(R.id.mainContent, newInstance$app_playStoreRelease).commitAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit create$lambda$0(PassCodeActivity passCodeActivity, OnBackPressedCallback addCallback) {
        BiometricUtils mBiometricUtils$app_playStoreRelease;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (!passCodeActivity.isLoading()) {
            if (!INSTANCE.isAppLock((Mode) Mode.getEntries().get(passCodeActivity.getIntent().getIntExtra(PARAM_MODE, Mode.AppLock.ordinal())))) {
                addCallback.setEnabled(false);
                passCodeActivity.getOnBackPressedDispatcher().onBackPressed();
            } else {
                PassCodeFragment passCodeFragment = passCodeActivity.mFragment;
                if (passCodeFragment != null && (mBiometricUtils$app_playStoreRelease = passCodeFragment.getMBiometricUtils$app_playStoreRelease()) != null) {
                    mBiometricUtils$app_playStoreRelease.cancelAuthentication();
                }
                passCodeActivity.moveTaskToBack(true);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        BiometricUtils mBiometricUtils$app_playStoreRelease;
        PassCodeFragment passCodeFragment = this.mFragment;
        if (passCodeFragment != null && (mBiometricUtils$app_playStoreRelease = passCodeFragment.getMBiometricUtils$app_playStoreRelease()) != null) {
            mBiometricUtils$app_playStoreRelease.cancelAuthentication();
        }
        super.onPause();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void onUpdateCopies() {
        PassCodeFragment passCodeFragment = this.mFragment;
        if (passCodeFragment != null) {
            passCodeFragment.onUpdateCopies$app_playStoreRelease();
        }
        updateCopies(new Function1() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onUpdateCopies$lambda$1;
                onUpdateCopies$lambda$1 = PassCodeActivity.onUpdateCopies$lambda$1(PassCodeActivity.this, ((Boolean) obj).booleanValue());
                return onUpdateCopies$lambda$1;
            }
        });
    }

    public static final Unit onUpdateCopies$lambda$1(PassCodeActivity passCodeActivity, boolean z) {
        PassCodeFragment passCodeFragment = passCodeActivity.mFragment;
        if (passCodeFragment != null) {
            passCodeFragment.onCopiesUpdated$app_playStoreRelease(z);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: PassCodeActivity.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010-\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J$\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u001c\u00106\u001a\u00020&2\b\u00107\u001a\u0004\u0018\u0001012\b\b\u0002\u00108\u001a\u00020 H\u0002J\u0018\u00109\u001a\u00020&2\u0006\u0010:\u001a\u0002012\u0006\u0010;\u001a\u000201H\u0002J\u0012\u0010<\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u000101H\u0002J\u0012\u0010>\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u000101H\u0002J\u0012\u0010?\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u000101H\u0002J\b\u0010@\u001a\u00020&H\u0016J\b\u0010A\u001a\u00020&H\u0016J\u0012\u0010B\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u000101H\u0002J\b\u0010C\u001a\u00020\u001cH\u0002J\u0010\u0010D\u001a\u00020&2\u0006\u0010E\u001a\u00020\u001cH\u0002J\u0018\u0010F\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020G2\u0006\u0010H\u001a\u00020 H\u0002J\u0010\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u00020\u0015H\u0002J\b\u0010K\u001a\u00020&H\u0002J\u0010\u0010L\u001a\u00020&2\u0006\u0010?\u001a\u00020 H\u0002J\b\u0010M\u001a\u00020&H\u0002J\b\u0010N\u001a\u00020&H\u0002J\u0010\u0010O\u001a\u00020&2\u0006\u0010P\u001a\u00020 H\u0002J\b\u0010Q\u001a\u00020&H\u0002J\b\u0010R\u001a\u00020&H\u0002J\u001a\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020U2\b\b\u0002\u0010V\u001a\u00020WH\u0002J\b\u0010X\u001a\u00020&H\u0002J\b\u0010Y\u001a\u00020&H\u0002J\u0010\u0010Z\u001a\u00020&2\u0006\u0010[\u001a\u00020 H\u0002J\r\u0010\\\u001a\u00020&H\u0000¢\u0006\u0002\b]J\u0015\u0010^\u001a\u00020&2\u0006\u0010_\u001a\u00020 H\u0000¢\u0006\u0002\b`R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R\u000e\u0010(\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeActivity$PassCodeFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mAuthorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "getMAuthorizationViewModel", "()Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "mAuthorizationViewModel$delegate", "Lkotlin/Lazy;", "mBiometricUtils", "Lcom/moneyfarm/core/utils/BiometricUtils;", "getMBiometricUtils$app_playStoreRelease", "()Lcom/moneyfarm/core/utils/BiometricUtils;", "mBiometricUtils$delegate", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "normal", "Landroid/graphics/drawable/Drawable;", "filled", "normalColorRes", "", "selectedColorRes", "btns", "", "Landroid/widget/TextView;", "[Landroid/widget/TextView;", "currentPin", "", PinManager.SH_PREF_PIN, "repeatPin", "animating", "", "mode", "Lcom/moneyfarm/sections/account/security/PassCodeActivity$Mode;", "launchDashboardOnLogin", "updatingCopies", "updatingCopiesSynchronizer", "", "Lkotlin/Unit;", "performLoginOnCopiesUpdated", "forcePinAccess", "wrongAttempts", "binding", "Lcom/moneyfarm/databinding/ScreenPasscodeBinding;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "setup", "v", "autoStartBiometricAuth", "animateViews", "outView", "inView", "animateToPin", "view", "animateToFingerprint", "reset", "onResume", "onPause", "update", "getCurrentPin", "setCurrentPin", "p", "setPin", "Landroid/widget/ImageView;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "setPinUnderscore", "pinLength", "pinFinished", "animateFields", "pinEnteredIncorrectly", "pinEnteredCorrectly", "onPinLoginCallback", "success", "disableButtonsShorty", "onDeleteClick", "showRetry", "handler", "Landroid/os/Handler;", "delay", "", "authenticate", "onLogout", "onLogin", "fromUserInput", "onUpdateCopies", "onUpdateCopies$app_playStoreRelease", "onCopiesUpdated", "hasDiff", "onCopiesUpdated$app_playStoreRelease", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PassCodeFragment extends MfAbsFragment {
        private boolean animating;
        private ScreenPasscodeBinding binding;
        private final TextView[] btns;
        private String currentPin;
        private Drawable filled;
        private boolean forcePinAccess;
        private boolean launchDashboardOnLogin;

        /* renamed from: mAuthorizationViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mAuthorizationViewModel;

        /* renamed from: mBiometricUtils$delegate, reason: from kotlin metadata */
        private final Lazy mBiometricUtils;
        private Mode mode;
        private Drawable normal;
        private int normalColorRes;
        private boolean performLoginOnCopiesUpdated;
        private String pin;
        private String repeatPin;
        private int selectedColorRes;
        private boolean updatingCopies;
        private Unit updatingCopiesSynchronizer;
        private int wrongAttempts;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: PassCodeActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Mode.values().length];
                try {
                    iArr[Mode.AppLock.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Mode.AppLockForcePin.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Mode.SetPin.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Mode.ChangePin.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Mode.RequestPin.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [org.koin.core.qualifier.Qualifier, kotlin.jvm.functions.Function0] */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6 */
        public PassCodeFragment() {
            final PassCodeFragment passCodeFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mAuthorizationViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<AuthorizationViewModel>() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.signup.AuthorizationViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final AuthorizationViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            final PassCodeFragment passCodeFragment2 = this;
            final String str = 0;
            str = 0;
            this.mBiometricUtils = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<BiometricUtils>() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.utils.BiometricUtils, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final BiometricUtils invoke() {
                    ComponentCallbacks componentCallbacks = passCodeFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(BiometricUtils.class), str, str);
                }
            });
            this.btns = new TextView[12];
            if (Datamanager.INSTANCE.usePin() && Datamanager.INSTANCE.getPin().length() > 0) {
                str = Datamanager.INSTANCE.getPin();
            }
            this.currentPin = str;
            this.pin = "";
            this.mode = Mode.AppLock;
            this.launchDashboardOnLogin = true;
            this.updatingCopiesSynchronizer = Unit.INSTANCE;
        }

        /* compiled from: PassCodeActivity.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeActivity$PassCodeFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/security/PassCodeActivity$PassCodeFragment;", "modeOrdinal", "", "launchDashboardOnLogin", "", "newInstance$app_playStoreRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final PassCodeFragment newInstance$app_playStoreRelease(int modeOrdinal, boolean launchDashboardOnLogin) {
                Bundle bundle = new Bundle();
                bundle.putInt(PassCodeActivity.PARAM_MODE, modeOrdinal);
                bundle.putBoolean(PassCodeActivity.PARAM_LAUNCH_DASHBOARD_ON_LOGIN, launchDashboardOnLogin);
                PassCodeFragment passCodeFragment = new PassCodeFragment();
                passCodeFragment.setArguments(bundle);
                return passCodeFragment;
            }
        }

        private final AuthorizationViewModel getMAuthorizationViewModel() {
            return (AuthorizationViewModel) this.mAuthorizationViewModel.getValue();
        }

        public final BiometricUtils getMBiometricUtils$app_playStoreRelease() {
            return (BiometricUtils) this.mBiometricUtils.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return (PassCodeActivity.INSTANCE.isAppLock(this.mode) || this.mode == Mode.RequestPin) ? TrackableScreen.PINProtection : TrackableScreen.PINCreation;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EnumEntries<Mode> entries = Mode.getEntries();
            Bundle arguments = getArguments();
            this.mode = (Mode) entries.get(arguments != null ? arguments.getInt(PassCodeActivity.PARAM_MODE, Mode.AppLock.ordinal()) : Mode.AppLock.ordinal());
            Bundle arguments2 = getArguments();
            this.launchDashboardOnLogin = arguments2 != null ? arguments2.getBoolean(PassCodeActivity.PARAM_LAUNCH_DASHBOARD_ON_LOGIN) : true;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup r20, Bundle savedInstanceState) {
            String m12700smithersCeaDx_A;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenPasscodeBinding inflate = ScreenPasscodeBinding.inflate(inflater, r20, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenPasscodeBinding screenPasscodeBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final View onInflateView = onInflateView(root);
            int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
            if (i == 1 || i == 2) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14899getPinProtectionTitleJxLJQgU(), new MfSParam[0]);
            } else if (i == 3) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14892getPinCreateTitleJxLJQgU(), new MfSParam[0]);
            } else if (i == 4) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14888getPinChangeTitleJxLJQgU(), new MfSParam[0]);
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14900getPinRequiredTitleJxLJQgU(), new MfSParam[0]);
            }
            setupToolbar(m12700smithersCeaDx_A, !PassCodeActivity.INSTANCE.isAppLock(this.mode));
            this.normal = ContextCompat.getDrawable(onInflateView.getContext(), R.drawable.ic_passcode_circle);
            this.filled = ContextCompat.getDrawable(onInflateView.getContext(), R.drawable.ic_passcode_circle_filled);
            this.normalColorRes = com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular;
            this.selectedColorRes = com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular;
            TextView[] textViewArr = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding2 = this.binding;
            if (screenPasscodeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding2 = null;
            }
            textViewArr[0] = screenPasscodeBinding2.btn0;
            TextView[] textViewArr2 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding3 = null;
            }
            textViewArr2[1] = screenPasscodeBinding3.btn1;
            TextView[] textViewArr3 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding4 = this.binding;
            if (screenPasscodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding4 = null;
            }
            textViewArr3[2] = screenPasscodeBinding4.btn2;
            TextView[] textViewArr4 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding5 = this.binding;
            if (screenPasscodeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding5 = null;
            }
            textViewArr4[3] = screenPasscodeBinding5.btn3;
            TextView[] textViewArr5 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding6 = this.binding;
            if (screenPasscodeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding6 = null;
            }
            textViewArr5[4] = screenPasscodeBinding6.btn4;
            TextView[] textViewArr6 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding7 = this.binding;
            if (screenPasscodeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding7 = null;
            }
            textViewArr6[5] = screenPasscodeBinding7.btn5;
            TextView[] textViewArr7 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding8 = this.binding;
            if (screenPasscodeBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding8 = null;
            }
            textViewArr7[6] = screenPasscodeBinding8.btn6;
            TextView[] textViewArr8 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding9 = this.binding;
            if (screenPasscodeBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding9 = null;
            }
            textViewArr8[7] = screenPasscodeBinding9.btn7;
            TextView[] textViewArr9 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding10 = this.binding;
            if (screenPasscodeBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding10 = null;
            }
            textViewArr9[8] = screenPasscodeBinding10.btn8;
            TextView[] textViewArr10 = this.btns;
            ScreenPasscodeBinding screenPasscodeBinding11 = this.binding;
            if (screenPasscodeBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding11 = null;
            }
            textViewArr10[9] = screenPasscodeBinding11.btn9;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeActivity.PassCodeFragment.onCreateView$lambda$0(PassCodeActivity.PassCodeFragment.this, onInflateView, view);
                }
            };
            for (TextView textView : this.btns) {
                if (textView != null) {
                    DSExtensionsKt.setTextColorRes(textView, this.normalColorRes);
                }
                if (textView != null) {
                    textView.setOnClickListener(onClickListener);
                }
            }
            ScreenPasscodeBinding screenPasscodeBinding12 = this.binding;
            if (screenPasscodeBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding12 = null;
            }
            ImageView imageView = screenPasscodeBinding12.btnFingerprint;
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("finger-access");
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(IconInterface.drawable$default(icon, context, 40, 0, com.moneyfarm.designSystem.R.color.TextLabelRegular, 4, null));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeActivity.PassCodeFragment.this.animateToFingerprint(onInflateView);
                }
            });
            ScreenPasscodeBinding screenPasscodeBinding13 = this.binding;
            if (screenPasscodeBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding13 = null;
            }
            ImageView imageView2 = screenPasscodeBinding13.fingerprintIcon;
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("finger-access");
            Context context2 = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            imageView2.setImageDrawable(IconInterface.drawable$default(icon2, context2, 65, 0, com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular, 4, null));
            ScreenPasscodeBinding screenPasscodeBinding14 = this.binding;
            if (screenPasscodeBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding14 = null;
            }
            TextView btnDelete = screenPasscodeBinding14.btnDelete;
            Intrinsics.checkNotNullExpressionValue(btnDelete, "btnDelete");
            DSExtensionsKt.setTextColorRes(btnDelete, this.normalColorRes);
            ScreenPasscodeBinding screenPasscodeBinding15 = this.binding;
            if (screenPasscodeBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding15 = null;
            }
            screenPasscodeBinding15.btnDelete.setAlpha(0.0f);
            ScreenPasscodeBinding screenPasscodeBinding16 = this.binding;
            if (screenPasscodeBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding16 = null;
            }
            screenPasscodeBinding16.btnDelete.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeActivity.PassCodeFragment.onCreateView$lambda$5(PassCodeActivity.PassCodeFragment.this, onInflateView, view);
                }
            });
            ScreenPasscodeBinding screenPasscodeBinding17 = this.binding;
            if (screenPasscodeBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding17 = null;
            }
            screenPasscodeBinding17.logout.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeActivity.PassCodeFragment.this.onLogout();
                }
            });
            ScreenPasscodeBinding screenPasscodeBinding18 = this.binding;
            if (screenPasscodeBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding18 = null;
            }
            screenPasscodeBinding18.header.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin36), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
            ScreenPasscodeBinding screenPasscodeBinding19 = this.binding;
            if (screenPasscodeBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding19 = null;
            }
            screenPasscodeBinding19.error.setText(this.currentPin == null ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14891getPinCreateErrorMismatchJxLJQgU(), new MfSParam[0]) : MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14886getPinChangeErrorMismatchJxLJQgU(), new MfSParam[0]));
            ScreenPasscodeBinding screenPasscodeBinding20 = this.binding;
            if (screenPasscodeBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding20 = null;
            }
            screenPasscodeBinding20.logout.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14897getPinProtectionForgotJxLJQgU(), new MfSParam[0]));
            ScreenPasscodeBinding screenPasscodeBinding21 = this.binding;
            if (screenPasscodeBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding21 = null;
            }
            screenPasscodeBinding21.fingerprintHeader.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14894getPinProtectionBiometricTitleJxLJQgU(), new MfSParam[0]), 17);
            ScreenPasscodeBinding screenPasscodeBinding22 = this.binding;
            if (screenPasscodeBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding22 = null;
            }
            screenPasscodeBinding22.fingerprintHeader.removePaddingTop(true);
            ScreenPasscodeBinding screenPasscodeBinding23 = this.binding;
            if (screenPasscodeBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding23 = null;
            }
            LinkSimple linkSimple = screenPasscodeBinding23.fingerprintRetry;
            linkSimple.setVisibility(4);
            linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14898getPinProtectionRetryJxLJQgU(), new MfSParam[0]));
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeActivity.PassCodeFragment.this.authenticate();
                }
            });
            ScreenPasscodeBinding screenPasscodeBinding24 = this.binding;
            if (screenPasscodeBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding = screenPasscodeBinding24;
            }
            LinkSimple linkSimple2 = screenPasscodeBinding.fingerprintUsePin;
            linkSimple2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14895getPinProtectionBiometricUsePinJxLJQgU(), new MfSParam[0]));
            linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeActivity.PassCodeFragment.this.animateToPin(onInflateView);
                }
            });
            reset(onInflateView);
            update(onInflateView);
            return onInflateView;
        }

        public static final void onCreateView$lambda$0(PassCodeFragment passCodeFragment, View view, View view2) {
            if (view2 instanceof TextView) {
                isNotAttached.performHapticFeedback(view);
                passCodeFragment.setCurrentPin(passCodeFragment.getCurrentPin() + ((Object) ((TextView) view2).getText()));
            }
        }

        public static final void onCreateView$lambda$5(PassCodeFragment passCodeFragment, View view, View view2) {
            ScreenPasscodeBinding screenPasscodeBinding = passCodeFragment.binding;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            if (screenPasscodeBinding.btnDelete.getAlpha() > 0.0f) {
                isNotAttached.performHapticFeedback(view);
            }
            passCodeFragment.onDeleteClick();
        }

        public static /* synthetic */ void setup$default(PassCodeFragment passCodeFragment, View view, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            passCodeFragment.setup(view, z);
        }

        private final void setup(View v, boolean autoStartBiometricAuth) {
            if (v == null) {
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
            ScreenPasscodeBinding screenPasscodeBinding = null;
            if (i != 1 && i != 2) {
                if (i == 3) {
                    ScreenPasscodeBinding screenPasscodeBinding2 = this.binding;
                    if (screenPasscodeBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding2 = null;
                    }
                    screenPasscodeBinding2.header.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14890getPinCreateCaptionNewPinJxLJQgU(), new MfSParam[0]), 17);
                    ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
                    if (screenPasscodeBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding3 = null;
                    }
                    screenPasscodeBinding3.accessMFLogo.setVisibility(8);
                    Toolbar toolbar = getToolbar();
                    if (toolbar != null) {
                        toolbar.setVisibility(0);
                    }
                    ScreenPasscodeBinding screenPasscodeBinding4 = this.binding;
                    if (screenPasscodeBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding4 = null;
                    }
                    screenPasscodeBinding4.logout.setVisibility(4);
                    ScreenPasscodeBinding screenPasscodeBinding5 = this.binding;
                    if (screenPasscodeBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        screenPasscodeBinding = screenPasscodeBinding5;
                    }
                    screenPasscodeBinding.error.setVisibility(0);
                    return;
                }
                if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                ScreenPasscodeBinding screenPasscodeBinding6 = this.binding;
                if (screenPasscodeBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenPasscodeBinding6 = null;
                }
                screenPasscodeBinding6.header.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14884getPinChangeCaptionCurrentPinJxLJQgU(), new MfSParam[0]), 17);
                ScreenPasscodeBinding screenPasscodeBinding7 = this.binding;
                if (screenPasscodeBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenPasscodeBinding7 = null;
                }
                screenPasscodeBinding7.accessMFLogo.setVisibility(8);
                Toolbar toolbar2 = getToolbar();
                if (toolbar2 != null) {
                    toolbar2.setVisibility(0);
                }
                ScreenPasscodeBinding screenPasscodeBinding8 = this.binding;
                if (screenPasscodeBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenPasscodeBinding8 = null;
                }
                screenPasscodeBinding8.logout.setVisibility(0);
                ScreenPasscodeBinding screenPasscodeBinding9 = this.binding;
                if (screenPasscodeBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenPasscodeBinding = screenPasscodeBinding9;
                }
                screenPasscodeBinding.error.setVisibility(0);
                return;
            }
            ScreenPasscodeBinding screenPasscodeBinding10 = this.binding;
            if (screenPasscodeBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding10 = null;
            }
            screenPasscodeBinding10.header.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14896getPinProtectionCaptionJxLJQgU(), new MfSParam[0]), 17);
            ScreenPasscodeBinding screenPasscodeBinding11 = this.binding;
            if (screenPasscodeBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding11 = null;
            }
            ImageView imageView = screenPasscodeBinding11.accessMFLogo;
            DeveloperOptionsActivity.INSTANCE.setup(imageView);
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular));
            imageView.setVisibility(0);
            Toolbar toolbar3 = getToolbar();
            if (toolbar3 != null) {
                toolbar3.setVisibility(8);
            }
            ScreenPasscodeBinding screenPasscodeBinding12 = this.binding;
            if (screenPasscodeBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding12 = null;
            }
            screenPasscodeBinding12.logout.setVisibility(0);
            ScreenPasscodeBinding screenPasscodeBinding13 = this.binding;
            if (screenPasscodeBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding13 = null;
            }
            screenPasscodeBinding13.error.setVisibility(4);
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    this.mode = Mode.AppLock;
                    animateToPin(v);
                }
            } else if (Datamanager.INSTANCE.useFingerprint()) {
                BiometricUtils mBiometricUtils$app_playStoreRelease = getMBiometricUtils$app_playStoreRelease();
                Context context2 = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (!mBiometricUtils$app_playStoreRelease.hasEnrolledBiometricData(context2)) {
                    Datamanager.INSTANCE.removeUseFingerprint();
                } else {
                    ScreenPasscodeBinding screenPasscodeBinding14 = this.binding;
                    if (screenPasscodeBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding14 = null;
                    }
                    screenPasscodeBinding14.btnFingerprint.setVisibility(0);
                    ScreenPasscodeBinding screenPasscodeBinding15 = this.binding;
                    if (screenPasscodeBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        screenPasscodeBinding = screenPasscodeBinding15;
                    }
                    ImageView imageView2 = screenPasscodeBinding.fingerprintIcon;
                    Context context3 = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    imageView2.setColorFilter(DSExtensionsKt.tokenToColor(context3, com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular));
                }
            }
            if (!Datamanager.INSTANCE.useFingerprint() || this.forcePinAccess) {
                return;
            }
            if (autoStartBiometricAuth) {
                authenticate();
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity.PassCodeFragment.setup$lambda$12(PassCodeActivity.PassCodeFragment.this);
                }
            });
        }

        public static final void setup$lambda$12(PassCodeFragment passCodeFragment) {
            ScreenPasscodeBinding screenPasscodeBinding = passCodeFragment.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            screenPasscodeBinding.pinWrapper.setAlpha(0.0f);
            ScreenPasscodeBinding screenPasscodeBinding3 = passCodeFragment.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding3 = null;
            }
            screenPasscodeBinding3.pinWrapper.setVisibility(4);
            ScreenPasscodeBinding screenPasscodeBinding4 = passCodeFragment.binding;
            if (screenPasscodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding4;
            }
            screenPasscodeBinding2.fingerprintWrapper.setVisibility(0);
        }

        private final void animateViews(View outView, View inView) {
            outView.animate().setDuration(100L).alpha(0.0f).setListener(new PassCodeActivity$PassCodeFragment$animateViews$1(outView, inView, this));
        }

        public final void animateToPin(View view) {
            if (view == null) {
                return;
            }
            this.forcePinAccess = true;
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            LinearLayout fingerprintWrapper = screenPasscodeBinding.fingerprintWrapper;
            Intrinsics.checkNotNullExpressionValue(fingerprintWrapper, "fingerprintWrapper");
            LinearLayout linearLayout = fingerprintWrapper;
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding3;
            }
            LinearLayout pinWrapper = screenPasscodeBinding2.pinWrapper;
            Intrinsics.checkNotNullExpressionValue(pinWrapper, "pinWrapper");
            animateViews(linearLayout, pinWrapper);
            getMBiometricUtils$app_playStoreRelease().cancelAuthentication();
        }

        public final void animateToFingerprint(View view) {
            if (view == null) {
                return;
            }
            this.forcePinAccess = false;
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            LinearLayout pinWrapper = screenPasscodeBinding.pinWrapper;
            Intrinsics.checkNotNullExpressionValue(pinWrapper, "pinWrapper");
            LinearLayout linearLayout = pinWrapper;
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding3;
            }
            LinearLayout fingerprintWrapper = screenPasscodeBinding2.fingerprintWrapper;
            Intrinsics.checkNotNullExpressionValue(fingerprintWrapper, "fingerprintWrapper");
            animateViews(linearLayout, fingerprintWrapper);
        }

        public final void reset(View view) {
            if (view == null) {
                return;
            }
            this.currentPin = (!Datamanager.INSTANCE.usePin() || Datamanager.INSTANCE.getPin().length() <= 0) ? null : Datamanager.INSTANCE.getPin();
            this.pin = "";
            this.repeatPin = null;
            setup$default(this, view, false, 2, null);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            setup$default(this, getView(), false, 2, null);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onPause() {
            FragmentActivity activity;
            getMBiometricUtils$app_playStoreRelease().cancelAuthentication();
            super.onPause();
            if (PassCodeActivity.INSTANCE.isAppLock(this.mode) || (activity = getActivity()) == null) {
                return;
            }
            activity.finish();
        }

        public final void update(View view) {
            if (view == null || this.animating || isNotAttached.isNotAttached(getActivity())) {
                return;
            }
            String currentPin = getCurrentPin();
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            ImageView pin1 = screenPasscodeBinding.pin1;
            Intrinsics.checkNotNullExpressionValue(pin1, "pin1");
            String str = currentPin;
            setPin(pin1, str.length() > 0);
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding3 = null;
            }
            ImageView pin2 = screenPasscodeBinding3.pin2;
            Intrinsics.checkNotNullExpressionValue(pin2, "pin2");
            setPin(pin2, currentPin.length() > 1);
            ScreenPasscodeBinding screenPasscodeBinding4 = this.binding;
            if (screenPasscodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding4 = null;
            }
            ImageView pin3 = screenPasscodeBinding4.pin3;
            Intrinsics.checkNotNullExpressionValue(pin3, "pin3");
            setPin(pin3, currentPin.length() > 2);
            ScreenPasscodeBinding screenPasscodeBinding5 = this.binding;
            if (screenPasscodeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding5 = null;
            }
            ImageView pin4 = screenPasscodeBinding5.pin4;
            Intrinsics.checkNotNullExpressionValue(pin4, "pin4");
            setPin(pin4, currentPin.length() > 3);
            setPinUnderscore(currentPin.length());
            ScreenPasscodeBinding screenPasscodeBinding6 = this.binding;
            if (screenPasscodeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding6;
            }
            screenPasscodeBinding2.btnDelete.animate().alpha(str.length() == 0 ? 0.0f : 1.0f).setDuration(view.getContext().getResources().getInteger(android.R.integer.config_shortAnimTime));
        }

        private final String getCurrentPin() {
            String str = this.repeatPin;
            return str == null ? this.pin : str;
        }

        public final void setCurrentPin(String p) {
            View view = getView();
            if (view == null) {
                return;
            }
            if (this.repeatPin != null) {
                this.repeatPin = p;
            } else {
                this.pin = p;
            }
            update(view);
            if (p.length() == 4) {
                pinFinished();
                return;
            }
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            if (screenPasscodeBinding.error.getAlpha() > 0.99f) {
                ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
                if (screenPasscodeBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenPasscodeBinding2 = screenPasscodeBinding3;
                }
                screenPasscodeBinding2.error.animate().setStartDelay(200L).alpha(0.0f).start();
            }
        }

        private final void setPin(ImageView r3, boolean r4) {
            Drawable drawable = r4 ? this.filled : this.normal;
            if (Intrinsics.areEqual(drawable, r3.getDrawable())) {
                return;
            }
            r3.setImageDrawable(drawable);
            r3.setScaleX(0.0f);
            r3.setScaleY(0.0f);
            r3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        }

        private final void setPinUnderscore(int pinLength) {
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            View pin1Underscore = screenPasscodeBinding.pin1Underscore;
            Intrinsics.checkNotNullExpressionValue(pin1Underscore, "pin1Underscore");
            DSExtensionsKt.setBackgroundColorRes(pin1Underscore, pinLength == 0 ? this.selectedColorRes : this.normalColorRes);
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding3 = null;
            }
            View pin2Underscore = screenPasscodeBinding3.pin2Underscore;
            Intrinsics.checkNotNullExpressionValue(pin2Underscore, "pin2Underscore");
            DSExtensionsKt.setBackgroundColorRes(pin2Underscore, pinLength == 1 ? this.selectedColorRes : this.normalColorRes);
            ScreenPasscodeBinding screenPasscodeBinding4 = this.binding;
            if (screenPasscodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding4 = null;
            }
            View pin3Underscore = screenPasscodeBinding4.pin3Underscore;
            Intrinsics.checkNotNullExpressionValue(pin3Underscore, "pin3Underscore");
            DSExtensionsKt.setBackgroundColorRes(pin3Underscore, pinLength == 2 ? this.selectedColorRes : this.normalColorRes);
            ScreenPasscodeBinding screenPasscodeBinding5 = this.binding;
            if (screenPasscodeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding5;
            }
            View pin4Underscore = screenPasscodeBinding2.pin4Underscore;
            Intrinsics.checkNotNullExpressionValue(pin4Underscore, "pin4Underscore");
            DSExtensionsKt.setBackgroundColorRes(pin4Underscore, pinLength == 3 ? this.selectedColorRes : this.normalColorRes);
        }

        private final void pinFinished() {
            String str;
            String str2;
            String str3;
            View view = getView();
            if (view == null) {
                return;
            }
            disableButtonsShorty();
            if (PassCodeActivity.INSTANCE.isAppLock(this.mode) && (str3 = this.currentPin) != null) {
                if (Intrinsics.areEqual(str3, this.pin)) {
                    pinEnteredCorrectly();
                    return;
                } else {
                    pinEnteredIncorrectly();
                    return;
                }
            }
            if (this.mode == Mode.RequestPin && (str2 = this.currentPin) != null) {
                if (Intrinsics.areEqual(str2, this.pin)) {
                    onBackPressed(-1);
                    return;
                } else {
                    pinEnteredIncorrectly();
                    return;
                }
            }
            ScreenPasscodeBinding screenPasscodeBinding = null;
            if (this.mode == Mode.ChangePin && (str = this.currentPin) != null) {
                if (Intrinsics.areEqual(str, this.pin)) {
                    this.currentPin = null;
                    this.pin = "";
                    animateFields(false);
                    ScreenPasscodeBinding screenPasscodeBinding2 = this.binding;
                    if (screenPasscodeBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        screenPasscodeBinding = screenPasscodeBinding2;
                    }
                    screenPasscodeBinding.logout.setVisibility(4);
                    return;
                }
                pinEnteredIncorrectly();
                return;
            }
            String str4 = this.repeatPin;
            if (str4 == null) {
                this.repeatPin = "";
                animateFields(false);
                return;
            }
            if (Intrinsics.areEqual(this.pin, str4)) {
                Datamanager.INSTANCE.storePin(this.pin);
                Trackers.INSTANCE.trackEvent(new TrackableEvent.EnabledPasscode(true));
                BiometricUtils mBiometricUtils$app_playStoreRelease = getMBiometricUtils$app_playStoreRelease();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (mBiometricUtils$app_playStoreRelease.isHardwareAvailable(context)) {
                    BiometricUtils mBiometricUtils$app_playStoreRelease2 = getMBiometricUtils$app_playStoreRelease();
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    if (mBiometricUtils$app_playStoreRelease2.hasEnrolledBiometricData(context2)) {
                        Datamanager.INSTANCE.storeUseFingerprint(true);
                        Trackers.INSTANCE.trackEvent(new TrackableEvent.EnabledTouchId(true));
                    }
                }
                onBackPressed(-1);
                return;
            }
            this.pin = "";
            this.repeatPin = null;
            animateFields(true);
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding = screenPasscodeBinding3;
            }
            screenPasscodeBinding.error.animate().setStartDelay(0L).alpha(1.0f).start();
            view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity.PassCodeFragment.pinFinished$lambda$13(PassCodeActivity.PassCodeFragment.this);
                }
            }, 1500L);
        }

        public static final void pinFinished$lambda$13(PassCodeFragment passCodeFragment) {
            ScreenPasscodeBinding screenPasscodeBinding = passCodeFragment.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            if (screenPasscodeBinding.error.getAlpha() > 0.99f) {
                ScreenPasscodeBinding screenPasscodeBinding3 = passCodeFragment.binding;
                if (screenPasscodeBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenPasscodeBinding2 = screenPasscodeBinding3;
                }
                screenPasscodeBinding2.error.animate().setStartDelay(200L).alpha(0.0f).start();
            }
        }

        private final void animateFields(final boolean reset) {
            final View view = getView();
            if (view == null) {
                return;
            }
            final int i = reset ? -1 : 1;
            this.animating = true;
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            ViewPropertyAnimator animate = screenPasscodeBinding.header.animate();
            ScreenPasscodeBinding screenPasscodeBinding3 = this.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding3 = null;
            }
            animate.translationX((-screenPasscodeBinding3.header.getWidth()) * i).setListener(new AnimatorListenerAdapter() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$animateFields$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PassCodeActivity.Mode mode;
                    PassCodeActivity.Mode mode2;
                    ScreenPasscodeBinding screenPasscodeBinding4;
                    String str;
                    ScreenPasscodeBinding screenPasscodeBinding5;
                    ScreenPasscodeBinding screenPasscodeBinding6;
                    ScreenPasscodeBinding screenPasscodeBinding7;
                    ScreenPasscodeBinding screenPasscodeBinding8;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    if (reset) {
                        this.reset(view);
                    } else {
                        mode = this.mode;
                        if (mode == PassCodeActivity.Mode.SetPin) {
                            screenPasscodeBinding5 = this.binding;
                            if (screenPasscodeBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                screenPasscodeBinding5 = null;
                            }
                            screenPasscodeBinding5.header.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14889getPinCreateCaptionConfirmPinJxLJQgU(), new MfSParam[0]), 17);
                        } else {
                            mode2 = this.mode;
                            if (mode2 == PassCodeActivity.Mode.ChangePin) {
                                screenPasscodeBinding4 = this.binding;
                                if (screenPasscodeBinding4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    screenPasscodeBinding4 = null;
                                }
                                HeaderSimple headerSimple = screenPasscodeBinding4.header;
                                str = this.repeatPin;
                                headerSimple.setSubtitle(str == null ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14885getPinChangeCaptionNewPinJxLJQgU(), new MfSParam[0]) : MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14883getPinChangeCaptionConfirmPinJxLJQgU(), new MfSParam[0]), 17);
                            }
                        }
                    }
                    screenPasscodeBinding6 = this.binding;
                    if (screenPasscodeBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding6 = null;
                    }
                    HeaderSimple headerSimple2 = screenPasscodeBinding6.header;
                    screenPasscodeBinding7 = this.binding;
                    if (screenPasscodeBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding7 = null;
                    }
                    headerSimple2.setTranslationX(screenPasscodeBinding7.header.getWidth() * i);
                    screenPasscodeBinding8 = this.binding;
                    if (screenPasscodeBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding8 = null;
                    }
                    screenPasscodeBinding8.header.animate().translationX(0.0f).setListener(null).start();
                }
            }).start();
            ScreenPasscodeBinding screenPasscodeBinding4 = this.binding;
            if (screenPasscodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding4 = null;
            }
            ViewPropertyAnimator startDelay = screenPasscodeBinding4.pins.animate().setStartDelay(200L);
            ScreenPasscodeBinding screenPasscodeBinding5 = this.binding;
            if (screenPasscodeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding5;
            }
            startDelay.translationX((-screenPasscodeBinding2.pins.getWidth()) * i).setDuration(200L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$animateFields$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ScreenPasscodeBinding screenPasscodeBinding6;
                    ScreenPasscodeBinding screenPasscodeBinding7;
                    ScreenPasscodeBinding screenPasscodeBinding8;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    PassCodeActivity.PassCodeFragment.this.animating = false;
                    PassCodeActivity.PassCodeFragment.this.update(view);
                    screenPasscodeBinding6 = PassCodeActivity.PassCodeFragment.this.binding;
                    if (screenPasscodeBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding6 = null;
                    }
                    LinearLayout linearLayout = screenPasscodeBinding6.pins;
                    screenPasscodeBinding7 = PassCodeActivity.PassCodeFragment.this.binding;
                    if (screenPasscodeBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding7 = null;
                    }
                    linearLayout.setTranslationX(screenPasscodeBinding7.pins.getWidth() * i);
                    screenPasscodeBinding8 = PassCodeActivity.PassCodeFragment.this.binding;
                    if (screenPasscodeBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenPasscodeBinding8 = null;
                    }
                    screenPasscodeBinding8.pins.animate().setStartDelay(0L).translationX(0.0f).setDuration(200L).setInterpolator(new LinearInterpolator()).setListener(null).start();
                }
            }).start();
        }

        private final void pinEnteredIncorrectly() {
            final View view = getView();
            if (view == null) {
                return;
            }
            if (PassCodeActivity.INSTANCE.isAppLock(this.mode)) {
                int i = this.wrongAttempts + 1;
                this.wrongAttempts = i;
                if (i == 3) {
                    onLogout();
                    return;
                }
            }
            view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity.PassCodeFragment.pinEnteredIncorrectly$lambda$14(PassCodeActivity.PassCodeFragment.this, view);
                }
            }, 100L);
        }

        public static final void pinEnteredIncorrectly$lambda$14(PassCodeFragment passCodeFragment, final View view) {
            ScreenPasscodeBinding screenPasscodeBinding = passCodeFragment.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            ViewPropertyAnimator animate = screenPasscodeBinding.pins.animate();
            ScreenPasscodeBinding screenPasscodeBinding3 = passCodeFragment.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding3;
            }
            animate.translationX(screenPasscodeBinding2.pins.getWidth() / 100.0f).setDuration(500L).setInterpolator(new CycleInterpolator(3.0f)).setListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$pinEnteredIncorrectly$1$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PassCodeActivity.PassCodeFragment.this.pin = "";
                    PassCodeActivity.PassCodeFragment.this.update(view);
                }
            }).start();
        }

        private final void pinEnteredCorrectly() {
            if (isNotAttached.isNotAttached(getActivity())) {
                return;
            }
            setLoading(true);
            getMAuthorizationViewModel().pinLogin(requireActivity()).observe(getViewLifecycleOwner(), new PassCodeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit pinEnteredCorrectly$lambda$15;
                    pinEnteredCorrectly$lambda$15 = PassCodeActivity.PassCodeFragment.pinEnteredCorrectly$lambda$15(PassCodeActivity.PassCodeFragment.this, (LiveDataResult) obj);
                    return pinEnteredCorrectly$lambda$15;
                }
            }));
        }

        public static final Unit pinEnteredCorrectly$lambda$15(PassCodeFragment passCodeFragment, LiveDataResult liveDataResult) {
            if (liveDataResult instanceof LiveDataResult.Success) {
                passCodeFragment.onPinLoginCallback(true);
            } else if (liveDataResult instanceof LiveDataResult.ErrorException) {
                MfAlertUtils.INSTANCE.showError(passCodeFragment.getActivity(), MfError.INSTANCE.parse(((LiveDataResult.ErrorException) liveDataResult).getErr()));
                passCodeFragment.onPinLoginCallback(false);
            } else if (liveDataResult instanceof LiveDataResult.Failure) {
                LiveDataResult.Failure failure = (LiveDataResult.Failure) liveDataResult;
                if (failure.getErr() instanceof MfErrorEntity.AuthenticationFailed) {
                    passCodeFragment.onLogout();
                } else {
                    MfAlertUtils.INSTANCE.showError(passCodeFragment.getActivity(), failure.getErr());
                    passCodeFragment.onPinLoginCallback(false);
                }
            } else if (!(liveDataResult instanceof LiveDataResult.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }

        private final void onPinLoginCallback(boolean success) {
            setLoading(false);
            if (isNotAttached.isNotAttached(getActivity())) {
                return;
            }
            if (success) {
                onLogin(true);
                return;
            }
            this.wrongAttempts = -1;
            this.pin = "";
            update(getView());
            setup(getView(), false);
            showRetry(new Handler(Looper.getMainLooper()), 0L);
        }

        private final void disableButtonsShorty() {
            for (TextView textView : this.btns) {
                if (textView != null) {
                    textView.setEnabled(false);
                }
            }
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            screenPasscodeBinding.pins.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity.PassCodeFragment.disableButtonsShorty$lambda$16(PassCodeActivity.PassCodeFragment.this);
                }
            }, 500L);
        }

        public static final void disableButtonsShorty$lambda$16(PassCodeFragment passCodeFragment) {
            for (TextView textView : passCodeFragment.btns) {
                if (textView != null) {
                    textView.setEnabled(true);
                }
            }
        }

        private final void onDeleteClick() {
            String currentPin = getCurrentPin();
            if (currentPin.length() == 0) {
                return;
            }
            String substring = currentPin.substring(0, currentPin.length() - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            setCurrentPin(substring);
            update(getView());
        }

        public static /* synthetic */ void showRetry$default(PassCodeFragment passCodeFragment, Handler handler, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = 2000;
            }
            passCodeFragment.showRetry(handler, j);
        }

        private final void showRetry(Handler handler, long delay) {
            final View view = getView();
            if (view == null) {
                return;
            }
            handler.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity.PassCodeFragment.showRetry$lambda$17(PassCodeActivity.PassCodeFragment.this, view);
                }
            }, delay);
        }

        public static final void showRetry$lambda$17(PassCodeFragment passCodeFragment, View view) {
            if (isNotAttached.isNotAttached(passCodeFragment.getActivity())) {
                return;
            }
            ScreenPasscodeBinding screenPasscodeBinding = passCodeFragment.binding;
            ScreenPasscodeBinding screenPasscodeBinding2 = null;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            screenPasscodeBinding.fingerprintHeader.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14894getPinProtectionBiometricTitleJxLJQgU(), new MfSParam[0]), 17);
            ScreenPasscodeBinding screenPasscodeBinding3 = passCodeFragment.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding3 = null;
            }
            ImageView imageView = screenPasscodeBinding3.fingerprintIcon;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular));
            ScreenPasscodeBinding screenPasscodeBinding4 = passCodeFragment.binding;
            if (screenPasscodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding2 = screenPasscodeBinding4;
            }
            screenPasscodeBinding2.fingerprintRetry.setVisibility(0);
        }

        public final void authenticate() {
            final View view = getView();
            if (view == null) {
                return;
            }
            ScreenPasscodeBinding screenPasscodeBinding = this.binding;
            if (screenPasscodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding = null;
            }
            screenPasscodeBinding.fingerprintRetry.setVisibility(4);
            final String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14893getPinProtectionBiometricReasonJxLJQgU(), new MfSParam[0]);
            final String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14894getPinProtectionBiometricTitleJxLJQgU(), new MfSParam[0]);
            final String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]);
            final Handler handler = new Handler(Looper.getMainLooper());
            final String str = this.currentPin;
            if (str == null) {
                return;
            }
            getMBiometricUtils$app_playStoreRelease().cancelAuthentication();
            handler.post(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity.PassCodeFragment.authenticate$lambda$18(PassCodeActivity.PassCodeFragment.this, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, view, str, handler);
                }
            });
        }

        public static final void authenticate$lambda$18(PassCodeFragment passCodeFragment, String str, String str2, String str3, View view, String str4, Handler handler) {
            passCodeFragment.getMBiometricUtils$app_playStoreRelease().authenticate(passCodeFragment, str, str2, str3, new PassCodeActivity$PassCodeFragment$authenticate$1$1(passCodeFragment, view, str4, handler, str, str2, str3));
        }

        public final void onLogout() {
            final String loggedInEmail = Datamanager.INSTANCE.getLoggedInEmail();
            getMAuthorizationViewModel().logoutByKeeping2FA().observe(getViewLifecycleOwner(), new PassCodeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onLogout$lambda$19;
                    onLogout$lambda$19 = PassCodeActivity.PassCodeFragment.onLogout$lambda$19(PassCodeActivity.PassCodeFragment.this, loggedInEmail, (Boolean) obj);
                    return onLogout$lambda$19;
                }
            }));
        }

        public static final Unit onLogout$lambda$19(PassCodeFragment passCodeFragment, String str, Boolean bool) {
            LoginActivity.INSTANCE.launchInNewTask(passCodeFragment.getActivity(), str);
            FragmentActivity activity = passCodeFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
            return Unit.INSTANCE;
        }

        private final void onLogin(boolean fromUserInput) {
            synchronized (this.updatingCopiesSynchronizer) {
                if (this.updatingCopies) {
                    setLoading(true);
                    this.performLoginOnCopiesUpdated = fromUserInput;
                } else {
                    this.performLoginOnCopiesUpdated = false;
                    updateMe(new Function1() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit onLogin$lambda$22$lambda$20;
                            onLogin$lambda$22$lambda$20 = PassCodeActivity.PassCodeFragment.onLogin$lambda$22$lambda$20(PassCodeActivity.PassCodeFragment.this, (MfErrorEntity) obj);
                            return onLogin$lambda$22$lambda$20;
                        }
                    }, new Function1() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit onLogin$lambda$22$lambda$21;
                            onLogin$lambda$22$lambda$21 = PassCodeActivity.PassCodeFragment.onLogin$lambda$22$lambda$21(PassCodeActivity.PassCodeFragment.this, (UserEntity) obj);
                            return onLogin$lambda$22$lambda$21;
                        }
                    });
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public static final Unit onLogin$lambda$22$lambda$20(PassCodeFragment passCodeFragment, MfErrorEntity it) {
            Intrinsics.checkNotNullParameter(it, "it");
            passCodeFragment.setLoading(false);
            MfAlertUtils.INSTANCE.showError(passCodeFragment.getActivity(), it);
            passCodeFragment.onPinLoginCallback(false);
            return Unit.INSTANCE;
        }

        public static final Unit onLogin$lambda$22$lambda$21(PassCodeFragment passCodeFragment, UserEntity user) {
            Intrinsics.checkNotNullParameter(user, "user");
            Trackers.INSTANCE.trackEvent(new TrackableEvent.Login(user));
            if (passCodeFragment.launchDashboardOnLogin) {
                if (passCodeFragment.getMAuthorizationViewModel().shouldEnrollMFAOnLogin()) {
                    MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, passCodeFragment.getActivity(), MFAMode.RegisterDeviceAfterSignIn, null, Datamanager.INSTANCE.getLoggedInEmail(), null, null, null, null, 228, null);
                } else if (passCodeFragment.getMAuthorizationViewModel().shouldPromptForNotificationsPermission()) {
                    NotificationsPermissionPromptActivity.INSTANCE.launch(passCodeFragment.getActivity());
                } else {
                    DashboardActivity.INSTANCE.launch(passCodeFragment.getActivity());
                }
            }
            FragmentActivity activity = passCodeFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
            return Unit.INSTANCE;
        }

        public final void onUpdateCopies$app_playStoreRelease() {
            synchronized (this.updatingCopiesSynchronizer) {
                this.updatingCopies = true;
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void onCopiesUpdated$app_playStoreRelease(boolean hasDiff) {
            synchronized (this.updatingCopiesSynchronizer) {
                this.updatingCopies = false;
                FragmentActivity activity = getActivity();
                if (activity == null) {
                    return;
                }
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.moneyfarm.MfApplication");
                if (((MfApplication) applicationContext).reloadApp(hasDiff)) {
                    this.launchDashboardOnLogin = true;
                }
                if (this.performLoginOnCopiesUpdated) {
                    onLogin(false);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
