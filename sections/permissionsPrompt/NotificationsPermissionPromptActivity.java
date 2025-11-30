package com.moneyfarm.sections.permissionsPrompt;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenPermissionPromptBinding;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: NotificationsPermissionPromptActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\r\u0010\b\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "Companion", "NotificationsPermissionPromptFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class NotificationsPermissionPromptActivity extends MfAbsUnsignedActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: NotificationsPermissionPromptActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) NotificationsPermissionPromptActivity.class));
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
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit create$lambda$0;
                create$lambda$0 = NotificationsPermissionPromptActivity.create$lambda$0((OnBackPressedCallback) obj);
                return create$lambda$0;
            }
        });
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, new NotificationsPermissionPromptFragment()).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0(OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        return Unit.INSTANCE;
    }

    /* compiled from: NotificationsPermissionPromptActivity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0002R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptActivity$NotificationsPermissionPromptFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "mVM", "Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "getMVM", "()Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "continueFlow", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class NotificationsPermissionPromptFragment extends MfAbsFragment {
        public static final int $stable = 8;
        private final ActivityResultLauncher<String> activityResultLauncher;

        /* renamed from: mVM$delegate, reason: from kotlin metadata */
        private final Lazy mVM;

        public NotificationsPermissionPromptFragment() {
            ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity$NotificationsPermissionPromptFragment$$ExternalSyntheticLambda0
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    NotificationsPermissionPromptActivity.NotificationsPermissionPromptFragment.activityResultLauncher$lambda$0(NotificationsPermissionPromptActivity.NotificationsPermissionPromptFragment.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
            this.activityResultLauncher = registerForActivityResult;
            final NotificationsPermissionPromptFragment notificationsPermissionPromptFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity$NotificationsPermissionPromptFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<NotificationsPermissionPromptViewModel>() { // from class: com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity$NotificationsPermissionPromptFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final NotificationsPermissionPromptViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(NotificationsPermissionPromptViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.PINSetupPrompt;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void activityResultLauncher$lambda$0(NotificationsPermissionPromptFragment notificationsPermissionPromptFragment, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            if (isGranted.booleanValue()) {
                notificationsPermissionPromptFragment.getMVM().onNotificationsPermissionGranted();
            } else {
                notificationsPermissionPromptFragment.getMVM().onNotificationsPermissionDenied();
            }
            notificationsPermissionPromptFragment.continueFlow();
        }

        private final NotificationsPermissionPromptViewModel getMVM() {
            return (NotificationsPermissionPromptViewModel) this.mVM.getValue();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenPermissionPromptBinding inflate = ScreenPermissionPromptBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            setupToolbar(getMVM().getPromptTitle(), false);
            HeaderIconMarkdown headerIconMarkdown = inflate.promptHeader;
            HeaderIconMarkdown.setIcon$default(headerIconMarkdown, getMVM().getPromptIllustration(), null, 2, null);
            HeaderIconMarkdown headerIconMarkdown2 = headerIconMarkdown;
            HeaderBaseMarkdown.setTitle$default(headerIconMarkdown2, getMVM().getPromptHeaderTitle(), 0, 2, null);
            HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown2, getMVM().getPromptHeaderMarkdown(), 0, null, 6, null);
            ButtonSimple buttonSimple = inflate.promptCTAContinue;
            buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple, getMVM().getPromptCtaCreate(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity$NotificationsPermissionPromptFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationsPermissionPromptActivity.NotificationsPermissionPromptFragment.onCreateView$lambda$3$lambda$2(NotificationsPermissionPromptActivity.NotificationsPermissionPromptFragment.this, view);
                }
            });
            ButtonSimple buttonSimple2 = inflate.promptCTASkip;
            buttonSimple2.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple2, getMVM().getPromptCtaSkip(), false, 2, null);
            buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity$NotificationsPermissionPromptFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationsPermissionPromptActivity.NotificationsPermissionPromptFragment.onCreateView$lambda$5$lambda$4(NotificationsPermissionPromptActivity.NotificationsPermissionPromptFragment.this, view);
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$3$lambda$2(NotificationsPermissionPromptFragment notificationsPermissionPromptFragment, View view) {
            notificationsPermissionPromptFragment.getMVM().onNotificationsPermissionConfirmed();
            if (Build.VERSION.SDK_INT >= 33) {
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (companion.canPostNotifications(context)) {
                    notificationsPermissionPromptFragment.continueFlow();
                } else {
                    PermissionUtils.INSTANCE.requestPermissionPostNotifications(notificationsPermissionPromptFragment.getActivity(), notificationsPermissionPromptFragment.activityResultLauncher);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$5$lambda$4(NotificationsPermissionPromptFragment notificationsPermissionPromptFragment, View view) {
            notificationsPermissionPromptFragment.getMVM().onNotificationsPermissionSkipped();
            notificationsPermissionPromptFragment.continueFlow();
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMVM().disablePromptForNotificationsPermission();
        }

        private final void continueFlow() {
            DashboardActivity.INSTANCE.launch(getActivity());
        }
    }
}
