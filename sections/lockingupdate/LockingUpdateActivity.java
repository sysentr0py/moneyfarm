package com.moneyfarm.sections.lockingupdate;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenLockingUpdateBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.lockingupdate.LockingUpdateActivity;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: LockingUpdateActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\r\u0010\b\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/lockingupdate/LockingUpdateActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "Companion", "LockingUpdateFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LockingUpdateActivity extends MfAbsUnsignedActivity {
    private static final String ALLOW_UPDATE = "ALLOW_UPDATE";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LockingUpdateActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/lockingupdate/LockingUpdateActivity$Companion;", "", "<init>", "()V", LockingUpdateActivity.ALLOW_UPDATE, "", "launch", "", "context", "Landroid/content/Context;", "allowUpdate", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, boolean allowUpdate) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) LockingUpdateActivity.class).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(32768).putExtra(LockingUpdateActivity.ALLOW_UPDATE, allowUpdate));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        create$app_playStoreRelease();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.lockingupdate.LockingUpdateActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit create$lambda$0;
                create$lambda$0 = LockingUpdateActivity.create$lambda$0(LockingUpdateActivity.this, (OnBackPressedCallback) obj);
                return create$lambda$0;
            }
        });
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, LockingUpdateFragment.INSTANCE.newInstance(getIntent().getBooleanExtra(ALLOW_UPDATE, true))).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0(LockingUpdateActivity lockingUpdateActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        lockingUpdateActivity.moveTaskToBack(true);
        return Unit.INSTANCE;
    }

    /* compiled from: LockingUpdateActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/lockingupdate/LockingUpdateActivity$LockingUpdateFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenLockingUpdateBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class LockingUpdateFragment extends MfAbsFragment {
        private ScreenLockingUpdateBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: LockingUpdateActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/lockingupdate/LockingUpdateActivity$LockingUpdateFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/lockingupdate/LockingUpdateActivity$LockingUpdateFragment;", "allowUpdate", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final LockingUpdateFragment newInstance(boolean allowUpdate) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(LockingUpdateActivity.ALLOW_UPDATE, allowUpdate);
                LockingUpdateFragment lockingUpdateFragment = new LockingUpdateFragment();
                lockingUpdateFragment.setArguments(bundle);
                return lockingUpdateFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenLockingUpdateBinding inflate = ScreenLockingUpdateBinding.inflate(getLayoutInflater(), container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenLockingUpdateBinding screenLockingUpdateBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            onInflateView(root);
            Bundle arguments = getArguments();
            if (arguments == null || arguments.getBoolean(LockingUpdateActivity.ALLOW_UPDATE)) {
                ScreenLockingUpdateBinding screenLockingUpdateBinding2 = this.binding;
                if (screenLockingUpdateBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding2 = null;
                }
                screenLockingUpdateBinding2.textViewTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13027getAppOutdatedVersionTitleJxLJQgU(), new MfSParam[0]));
                ScreenLockingUpdateBinding screenLockingUpdateBinding3 = this.binding;
                if (screenLockingUpdateBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding3 = null;
                }
                screenLockingUpdateBinding3.textViewSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13026getAppOutdatedVersionMarkdownAndroidJxLJQgU(), new MfSParam[0]));
                ScreenLockingUpdateBinding screenLockingUpdateBinding4 = this.binding;
                if (screenLockingUpdateBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding4 = null;
                }
                ButtonSimple.setText$default(screenLockingUpdateBinding4.btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13024getAppOutdatedVersionActionJxLJQgU(), new MfSParam[0]), false, 2, null);
                ScreenLockingUpdateBinding screenLockingUpdateBinding5 = this.binding;
                if (screenLockingUpdateBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding5 = null;
                }
                screenLockingUpdateBinding5.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.lockingupdate.LockingUpdateActivity$LockingUpdateFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LockingUpdateActivity.LockingUpdateFragment.onCreateView$lambda$0(LockingUpdateActivity.LockingUpdateFragment.this, view);
                    }
                });
            } else {
                ScreenLockingUpdateBinding screenLockingUpdateBinding6 = this.binding;
                if (screenLockingUpdateBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding6 = null;
                }
                screenLockingUpdateBinding6.textViewTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13023getAppOutdatedOsTitleJxLJQgU(), new MfSParam[0]));
                ScreenLockingUpdateBinding screenLockingUpdateBinding7 = this.binding;
                if (screenLockingUpdateBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding7 = null;
                }
                screenLockingUpdateBinding7.textViewSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13022getAppOutdatedOsMarkdownAndroidJxLJQgU(), new MfSParam[0]));
                ScreenLockingUpdateBinding screenLockingUpdateBinding8 = this.binding;
                if (screenLockingUpdateBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding8 = null;
                }
                ButtonSimple.setText$default(screenLockingUpdateBinding8.btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13020getAppOutdatedOsActionJxLJQgU(), new MfSParam[0]), false, 2, null);
                ScreenLockingUpdateBinding screenLockingUpdateBinding9 = this.binding;
                if (screenLockingUpdateBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenLockingUpdateBinding9 = null;
                }
                screenLockingUpdateBinding9.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.lockingupdate.LockingUpdateActivity$LockingUpdateFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LockingUpdateActivity.LockingUpdateFragment.onCreateView$lambda$1(LockingUpdateActivity.LockingUpdateFragment.this, view);
                    }
                });
            }
            ScreenLockingUpdateBinding screenLockingUpdateBinding10 = this.binding;
            if (screenLockingUpdateBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenLockingUpdateBinding = screenLockingUpdateBinding10;
            }
            ConstraintLayout root2 = screenLockingUpdateBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            return root2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$0(LockingUpdateFragment lockingUpdateFragment, View view) {
            CommonUtils.INSTANCE.openPlayStoreDetail(lockingUpdateFragment.getActivity());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$1(LockingUpdateFragment lockingUpdateFragment, View view) {
            CommonUtils.Companion companion = CommonUtils.INSTANCE;
            Context requireContext = lockingUpdateFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            companion.goToUpdateOSSetting(requireContext);
        }
    }
}
