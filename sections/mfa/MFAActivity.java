package com.moneyfarm.sections.mfa;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.BottomSheetWrapContentContent;
import com.moneyfarm.ui.ButtonSimple;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: MFAActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014R&\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "mFragment", "Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment;", "getMFragment$annotations", "getMFragment", "()Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment;", "setMFragment", "(Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "MFAFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MFAActivity extends MfAbsPinActivity {
    private static final String PARAM_AUTHENTICATORS = "PARAM_AUTHENTICATORS";
    private static final String PARAM_EMAIL = "PARAM_EMAIL";
    private static final String PARAM_ENROLLMENT = "PARAM_ENROLLMENT";
    private static final String PARAM_FULL_UNENROLLMENT = "PARAM_FULL_UNENROLLMENT";
    private static final String PARAM_MODE = "PARAM_MODE";
    private static final String PARAM_PASSWORD = "PARAM_PASSWORD";
    private static final String PARAM_TOKEN = "PARAM_TOKEN";
    private MFAFragment mFragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: MFAActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MFAMode.values().length];
            try {
                iArr[MFAMode.BindDevice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAMode.RegisterDevice.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getMFragment$annotations() {
    }

    /* compiled from: MFAActivity.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001cJk\u0010\u001d\u001a\u00020\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001fJy\u0010 \u001a\u00020\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\"2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAActivity$Companion;", "", "<init>", "()V", MFAActivity.PARAM_MODE, "", MFAActivity.PARAM_TOKEN, "PARAM_EMAIL", MFAActivity.PARAM_PASSWORD, MFAActivity.PARAM_AUTHENTICATORS, MFAActivity.PARAM_ENROLLMENT, MFAActivity.PARAM_FULL_UNENROLLMENT, "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "mode", "Lcom/moneyfarm/sections/mfa/MFAMode;", "token", "email", "password", "authenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "enrollment", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "fullUnEnrollment", "", "(Landroid/content/Context;Lcom/moneyfarm/sections/mfa/MFAMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/AuthEnrollment;Ljava/lang/Boolean;)Landroid/content/Intent;", "launch", "", "(Landroid/content/Context;Lcom/moneyfarm/sections/mfa/MFAMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/AuthEnrollment;Ljava/lang/Boolean;)V", "launchForResult", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "(Landroid/content/Context;Landroidx/activity/result/ActivityResultLauncher;Lcom/moneyfarm/sections/mfa/MFAMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/AuthEnrollment;Ljava/lang/Boolean;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static /* synthetic */ Intent getIntent$default(Companion companion, Context context, MFAMode mFAMode, String str, String str2, String str3, List list, AuthEnrollment authEnrollment, Boolean bool, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 16) != 0) {
                str3 = null;
            }
            return companion.getIntent(context, mFAMode, str, str2, str3, list, authEnrollment, bool);
        }

        private final Intent getIntent(Context context, MFAMode mode, String token, String email, String password, List<Auth0Authenticator> authenticators, AuthEnrollment enrollment, Boolean fullUnEnrollment) {
            Intent putExtra = new Intent(context, (Class<?>) MFAActivity.class).putExtra(MFAActivity.PARAM_MODE, mode.name()).putExtra(MFAActivity.PARAM_TOKEN, token).putExtra("PARAM_EMAIL", email).putExtra(MFAActivity.PARAM_PASSWORD, password).putExtra(MFAActivity.PARAM_AUTHENTICATORS, (Serializable) (authenticators != null ? (Auth0Authenticator[]) authenticators.toArray(new Auth0Authenticator[0]) : null)).putExtra(MFAActivity.PARAM_ENROLLMENT, enrollment).putExtra(MFAActivity.PARAM_FULL_UNENROLLMENT, fullUnEnrollment);
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            return putExtra;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void launch$default(Companion companion, Context context, MFAMode mFAMode, String str, String str2, String str3, List list, AuthEnrollment authEnrollment, Boolean bool, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 16) != 0) {
                str3 = null;
            }
            if ((i & 32) != 0) {
                list = null;
            }
            if ((i & 64) != 0) {
                authEnrollment = null;
            }
            if ((i & 128) != 0) {
                bool = null;
            }
            companion.launch(context, mFAMode, str, str2, str3, list, authEnrollment, bool);
        }

        public final void launch(Context context, MFAMode mode, String token, String email, String password, List<Auth0Authenticator> authenticators, AuthEnrollment enrollment, Boolean fullUnEnrollment) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (context != null) {
                context.startActivity(getIntent(context, mode, token, email, password, authenticators, enrollment, fullUnEnrollment));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void launchForResult$default(Companion companion, Context context, ActivityResultLauncher activityResultLauncher, MFAMode mFAMode, String str, String str2, String str3, List list, AuthEnrollment authEnrollment, Boolean bool, int i, Object obj) {
            if ((i & 8) != 0) {
                str = null;
            }
            if ((i & 16) != 0) {
                str2 = null;
            }
            if ((i & 32) != 0) {
                str3 = null;
            }
            if ((i & 64) != 0) {
                list = null;
            }
            if ((i & 128) != 0) {
                authEnrollment = null;
            }
            if ((i & 256) != 0) {
                bool = null;
            }
            companion.launchForResult(context, activityResultLauncher, mFAMode, str, str2, str3, list, authEnrollment, bool);
        }

        public final void launchForResult(Context context, ActivityResultLauncher<Intent> resultLauncher, MFAMode mode, String token, String email, String password, List<Auth0Authenticator> authenticators, AuthEnrollment enrollment, Boolean fullUnEnrollment) {
            Intrinsics.checkNotNullParameter(resultLauncher, "resultLauncher");
            Intrinsics.checkNotNullParameter(mode, "mode");
            resultLauncher.launch(getIntent(context, mode, token, email, password, authenticators, enrollment, fullUnEnrollment));
        }
    }

    public final MFAFragment getMFragment() {
        return this.mFragment;
    }

    public final void setMFragment(MFAFragment mFAFragment) {
        this.mFragment = mFAFragment;
    }

    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        Object obj2;
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.mfa.MFAActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                Unit onCreate$lambda$6;
                onCreate$lambda$6 = MFAActivity.onCreate$lambda$6(MFAActivity.this, (OnBackPressedCallback) obj3);
                return onCreate$lambda$6;
            }
        });
        MFAFragment.Companion companion = MFAFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra(PARAM_MODE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        MFAMode valueOf = MFAMode.valueOf(stringExtra);
        String stringExtra2 = getIntent().getStringExtra(PARAM_TOKEN);
        String stringExtra3 = getIntent().getStringExtra("PARAM_EMAIL");
        String stringExtra4 = getIntent().getStringExtra(PARAM_PASSWORD);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PARAM_AUTHENTICATORS, Auth0Authenticator[].class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PARAM_AUTHENTICATORS);
            if (!(serializableExtra instanceof Auth0Authenticator[])) {
                serializableExtra = null;
            }
            obj = (Serializable) ((Auth0Authenticator[]) serializableExtra);
        }
        Auth0Authenticator[] auth0AuthenticatorArr = obj instanceof Auth0Authenticator[] ? (Auth0Authenticator[]) obj : null;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj2 = intent2.getSerializableExtra(PARAM_ENROLLMENT, AuthEnrollment.class);
        } else {
            Object serializableExtra2 = intent2.getSerializableExtra(PARAM_ENROLLMENT);
            if (!(serializableExtra2 instanceof AuthEnrollment)) {
                serializableExtra2 = null;
            }
            obj2 = (Serializable) ((AuthEnrollment) serializableExtra2);
        }
        MFAFragment newInstance = companion.newInstance(valueOf, stringExtra2, stringExtra3, stringExtra4, auth0AuthenticatorArr, obj2 instanceof AuthEnrollment ? (AuthEnrollment) obj2 : null, getIntent().getBooleanExtra(PARAM_FULL_UNENROLLMENT, false));
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, newInstance).commitAllowingStateLoss();
        this.mFragment = newInstance;
    }

    public static final Unit onCreate$lambda$6(final MFAActivity mFAActivity, final OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        final MFAFragment mFAFragment = mFAActivity.mFragment;
        if (mFAFragment != null) {
            if (!mFAFragment.canGoBack()) {
                String stringExtra = mFAActivity.getIntent().getStringExtra(PARAM_MODE);
                if (stringExtra == null) {
                    stringExtra = "";
                }
                switch (WhenMappings.$EnumSwitchMapping$0[MFAMode.valueOf(stringExtra).ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
                        BottomSheetWrapContentContent bottomSheetWrapContentContent = new BottomSheetWrapContentContent(mFAActivity, null, 0, 6, null);
                        BottomSheetWrapContentContent.setUniconsIconWithRoundBG$default(bottomSheetWrapContentContent, HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null);
                        bottomSheetWrapContentContent.setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14422getMfaModalLeaveflowTitleJxLJQgU(), new MfSParam[0]));
                        bottomSheetWrapContentContent.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14421getMfaModalLeaveflowDescriptionJxLJQgU(), new MfSParam[0]));
                        bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14419getMfaModalLeaveflowActionConfirmJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.MFAActivity$$ExternalSyntheticLambda1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MFAActivity.onCreate$lambda$6$lambda$4$lambda$3$lambda$2$lambda$0(BottomSheetWrapContentDialog.this, mFAFragment, addCallback, mFAActivity, view);
                            }
                        });
                        bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14420getMfaModalLeaveflowActionRejectJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.MFAActivity$$ExternalSyntheticLambda2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                BottomSheetWrapContentDialog.this.dismiss();
                            }
                        });
                        Unit unit = Unit.INSTANCE;
                        bottomSheetWrapContentDialog.show(mFAFragment, bottomSheetWrapContentContent);
                        return Unit.INSTANCE;
                    case 5:
                    case 6:
                        mFAActivity.moveTaskToBack(true);
                        break;
                    default:
                        onCreate$lambda$6$lambda$4$goBack(mFAFragment, addCallback, mFAActivity);
                        break;
                }
            } else {
                return Unit.INSTANCE;
            }
        } else {
            addCallback.setEnabled(false);
            mFAActivity.getOnBackPressedDispatcher().onBackPressed();
        }
        return Unit.INSTANCE;
    }

    private static final void onCreate$lambda$6$lambda$4$goBack(MFAFragment mFAFragment, OnBackPressedCallback onBackPressedCallback, MFAActivity mFAActivity) {
        mFAFragment.getMVM$app_playStoreRelease().onClose();
        onBackPressedCallback.setEnabled(false);
        mFAActivity.getOnBackPressedDispatcher().onBackPressed();
    }

    public static final void onCreate$lambda$6$lambda$4$lambda$3$lambda$2$lambda$0(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, MFAFragment mFAFragment, OnBackPressedCallback onBackPressedCallback, MFAActivity mFAActivity, View view) {
        bottomSheetWrapContentDialog.dismiss();
        onCreate$lambda$6$lambda$4$goBack(mFAFragment, onBackPressedCallback, mFAActivity);
    }

    /* compiled from: MFAActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment;", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "<init>", "()V", "mVM", "Lcom/moneyfarm/sections/mfa/MFAViewModel;", "getMVM$app_playStoreRelease", "()Lcom/moneyfarm/sections/mfa/MFAViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupToolbarNavigationIcon", "showClose", "", "setupPages", "onPageChanged", "previousPosition", "", "currentPosition", "onFinished", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class MFAFragment extends AbsPagerWrapperFragment {

        /* renamed from: mVM$delegate, reason: from kotlin metadata */
        private final Lazy mVM;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: MFAActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MFAMode.values().length];
                try {
                    iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void setupPages() {
        }

        public MFAFragment() {
            final MFAFragment mFAFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.mfa.MFAActivity$MFAFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<MFAViewModel>() { // from class: com.moneyfarm.sections.mfa.MFAActivity$MFAFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.mfa.MFAViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final MFAViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(MFAViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: MFAActivity.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment;", "mode", "Lcom/moneyfarm/sections/mfa/MFAMode;", "token", "", "email", "password", "authenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "enrollment", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "fullUnEnrollment", "", "(Lcom/moneyfarm/sections/mfa/MFAMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/moneyfarm/data/network/model/Auth0Authenticator;Lcom/moneyfarm/data/publicApi/AuthEnrollment;Z)Lcom/moneyfarm/sections/mfa/MFAActivity$MFAFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final MFAFragment newInstance(MFAMode mode, String token, String email, String password, Auth0Authenticator[] authenticators, AuthEnrollment enrollment, boolean fullUnEnrollment) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                MFAFragment mFAFragment = new MFAFragment();
                Bundle bundle = new Bundle();
                bundle.putString(MFAActivity.PARAM_MODE, mode.name());
                bundle.putString(MFAActivity.PARAM_TOKEN, token);
                bundle.putString("PARAM_EMAIL", email);
                bundle.putString(MFAActivity.PARAM_PASSWORD, password);
                bundle.putSerializable(MFAActivity.PARAM_AUTHENTICATORS, (Serializable) authenticators);
                bundle.putSerializable(MFAActivity.PARAM_ENROLLMENT, enrollment);
                bundle.putBoolean(MFAActivity.PARAM_FULL_UNENROLLMENT, fullUnEnrollment);
                mFAFragment.setArguments(bundle);
                return mFAFragment;
            }
        }

        public final MFAViewModel getMVM$app_playStoreRelease() {
            return (MFAViewModel) this.mVM.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment, com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            String str;
            Auth0Authenticator[] auth0AuthenticatorArr;
            AuthEnrollment authEnrollment;
            Object obj;
            Object obj2;
            super.onCreate(savedInstanceState);
            MFAViewModel mVM$app_playStoreRelease = getMVM$app_playStoreRelease();
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString(MFAActivity.PARAM_MODE)) == null) {
                str = "";
            }
            mVM$app_playStoreRelease.setMode(MFAMode.valueOf(str));
            MFAViewModel mVM$app_playStoreRelease2 = getMVM$app_playStoreRelease();
            Bundle arguments2 = getArguments();
            mVM$app_playStoreRelease2.setToken(arguments2 != null ? arguments2.getString(MFAActivity.PARAM_TOKEN) : null);
            MFAViewModel mVM$app_playStoreRelease3 = getMVM$app_playStoreRelease();
            Bundle arguments3 = getArguments();
            mVM$app_playStoreRelease3.setEmail(arguments3 != null ? arguments3.getString("PARAM_EMAIL") : null);
            MFAViewModel mVM$app_playStoreRelease4 = getMVM$app_playStoreRelease();
            Bundle arguments4 = getArguments();
            mVM$app_playStoreRelease4.setPassword(arguments4 != null ? arguments4.getString(MFAActivity.PARAM_PASSWORD) : null);
            MFAViewModel mVM$app_playStoreRelease5 = getMVM$app_playStoreRelease();
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj2 = arguments5.getSerializable(MFAActivity.PARAM_AUTHENTICATORS, Auth0Authenticator[].class);
                } else {
                    Object serializable = arguments5.getSerializable(MFAActivity.PARAM_AUTHENTICATORS);
                    if (!(serializable instanceof Auth0Authenticator[])) {
                        serializable = null;
                    }
                    obj2 = (Serializable) ((Auth0Authenticator[]) serializable);
                }
                auth0AuthenticatorArr = (Auth0Authenticator[]) obj2;
            } else {
                auth0AuthenticatorArr = null;
            }
            if (!(auth0AuthenticatorArr instanceof Auth0Authenticator[])) {
                auth0AuthenticatorArr = null;
            }
            mVM$app_playStoreRelease5.setAuthenticators(auth0AuthenticatorArr != null ? ArraysKt.toList(auth0AuthenticatorArr) : null);
            MFAViewModel mVM$app_playStoreRelease6 = getMVM$app_playStoreRelease();
            Bundle arguments6 = getArguments();
            if (arguments6 != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = arguments6.getSerializable(MFAActivity.PARAM_ENROLLMENT, AuthEnrollment.class);
                } else {
                    Object serializable2 = arguments6.getSerializable(MFAActivity.PARAM_ENROLLMENT);
                    if (!(serializable2 instanceof AuthEnrollment)) {
                        serializable2 = null;
                    }
                    obj = (Serializable) ((AuthEnrollment) serializable2);
                }
                authEnrollment = (AuthEnrollment) obj;
            } else {
                authEnrollment = null;
            }
            mVM$app_playStoreRelease6.setEnrollment(authEnrollment instanceof AuthEnrollment ? authEnrollment : null);
            MFAViewModel mVM$app_playStoreRelease7 = getMVM$app_playStoreRelease();
            Bundle arguments7 = getArguments();
            mVM$app_playStoreRelease7.setFullUnEnrollment(arguments7 != null ? arguments7.getBoolean(MFAActivity.PARAM_FULL_UNENROLLMENT, false) : false);
            getMVM$app_playStoreRelease().onSetupPages(getPages());
        }

        @Override // com.moneyfarm.MfAbsFragment
        public void setupToolbarNavigationIcon(boolean showClose) {
            String str;
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString(MFAActivity.PARAM_MODE)) == null) {
                str = "";
            }
            int i = WhenMappings.$EnumSwitchMapping$0[MFAMode.valueOf(str).ordinal()];
            if (i != 1 && i != 2) {
                super.setupToolbarNavigationIcon(showClose);
                return;
            }
            if (showClose) {
                Toolbar toolbar = getToolbar();
                if (toolbar != null) {
                    toolbar.setNavigationIcon((Drawable) null);
                    return;
                }
                return;
            }
            super.setupToolbarNavigationIcon(false);
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void onPageChanged(int previousPosition, int currentPosition) {
            super.onPageChanged(previousPosition, currentPosition);
            if (previousPosition < currentPosition) {
                getMVM$app_playStoreRelease().onNextPage(getCurrentPage());
            }
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void onFinished() {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
