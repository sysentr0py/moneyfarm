package com.moneyfarm.sections.portfolio.assetTransfer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferAction;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AssetTransferActivity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "userId", "", "getUserId", "()Ljava/lang/String;", "userId$delegate", "Lkotlin/Lazy;", "userSign", "getUserSign", "userSign$delegate", "viewModel", "Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferViewModel;", "viewModel$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferEvent;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AssetTransferActivity extends MfAbsPinActivity {
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_SIGN = "user_name";

    /* renamed from: userId$delegate, reason: from kotlin metadata */
    private final Lazy userId = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String userId_delegate$lambda$0;
            userId_delegate$lambda$0 = AssetTransferActivity.userId_delegate$lambda$0(AssetTransferActivity.this);
            return userId_delegate$lambda$0;
        }
    });

    /* renamed from: userSign$delegate, reason: from kotlin metadata */
    private final Lazy userSign = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String userSign_delegate$lambda$1;
            userSign_delegate$lambda$1 = AssetTransferActivity.userSign_delegate$lambda$1(AssetTransferActivity.this);
            return userSign_delegate$lambda$1;
        }
    });

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AssetTransferActivity() {
        final AssetTransferActivity assetTransferActivity = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$2;
                viewModel_delegate$lambda$2 = AssetTransferActivity.viewModel_delegate$lambda$2(AssetTransferActivity.this);
                return viewModel_delegate$lambda$2;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AssetTransferViewModel>() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AssetTransferViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function02 = objArr;
                Function0 function03 = function0;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AssetTransferViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function03, 4, null);
            }
        });
    }

    /* compiled from: AssetTransferActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferActivity$Companion;", "", "<init>", "()V", "KEY_USER_ID", "", "KEY_USER_SIGN", "launch", "", "context", "Landroid/content/Context;", "userId", "userSign", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String userId, String userSign) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(userSign, "userSign");
            if (context != null) {
                Intent intent = new Intent(context, (Class<?>) AssetTransferActivity.class);
                intent.putExtra("user_id", userId);
                intent.putExtra(AssetTransferActivity.KEY_USER_SIGN, userSign);
                context.startActivity(intent);
            }
        }
    }

    private final String getUserId() {
        return (String) this.userId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String userId_delegate$lambda$0(AssetTransferActivity assetTransferActivity) {
        String stringExtra = assetTransferActivity.getIntent().getStringExtra("user_id");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getUserSign() {
        return (String) this.userSign.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String userSign_delegate$lambda$1(AssetTransferActivity assetTransferActivity) {
        String stringExtra = assetTransferActivity.getIntent().getStringExtra(KEY_USER_SIGN);
        return stringExtra == null ? "" : stringExtra;
    }

    private final AssetTransferViewModel getViewModel() {
        return (AssetTransferViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$2(AssetTransferActivity assetTransferActivity) {
        return ParametersHolderKt.parametersOf(assetTransferActivity.getUserId(), assetTransferActivity.getUserSign());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-298758388, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$12;
                onCreate$lambda$12 = AssetTransferActivity.onCreate$lambda$12(AssetTransferActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$12;
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12(final AssetTransferActivity assetTransferActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3540L1259,84@3525L1274:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-298758388, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity.onCreate.<anonymous> (AssetTransferActivity.kt:84)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(369428752, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$12$lambda$11;
                    onCreate$lambda$12$lambda$11 = AssetTransferActivity.onCreate$lambda$12$lambda$11(AssetTransferActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12$lambda$11(final AssetTransferActivity assetTransferActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@3574L1211,85@3558L1227:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(369428752, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity.onCreate.<anonymous>.<anonymous> (AssetTransferActivity.kt:85)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(843810352, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$12$lambda$11$lambda$10;
                    onCreate$lambda$12$lambda$11$lambda$10 = AssetTransferActivity.onCreate$lambda$12$lambda$11$lambda$10(AssetTransferActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12$lambda$11$lambda$10(final AssetTransferActivity assetTransferActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@3625L29,98@4258L12,99@4310L313,107@4667L78,96@4158L609:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(843810352, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AssetTransferActivity.kt:86)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(assetTransferActivity.getViewModel().getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            AssetTransferEvent onCreate$lambda$12$lambda$11$lambda$10$lambda$3 = onCreate$lambda$12$lambda$11$lambda$10$lambda$3(collectAsStateWithLifecycle);
            if (!Intrinsics.areEqual(onCreate$lambda$12$lambda$11$lambda$10$lambda$3, AssetTransferEvent.Idle.INSTANCE)) {
                if (!(onCreate$lambda$12$lambda$11$lambda$10$lambda$3 instanceof AssetTransferEvent.SendEmail)) {
                    throw new NoWhenBranchMatchedException();
                }
                assetTransferActivity.getViewModel().onAction(AssetTransferAction.None.INSTANCE);
                AssetTransferEvent onCreate$lambda$12$lambda$11$lambda$10$lambda$32 = onCreate$lambda$12$lambda$11$lambda$10$lambda$3(collectAsStateWithLifecycle);
                Intrinsics.checkNotNull(onCreate$lambda$12$lambda$11$lambda$10$lambda$32, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferEvent.SendEmail");
                assetTransferActivity.startActivity(Intent.createChooser(new Intent("android.intent.action.SENDTO", ((AssetTransferEvent.SendEmail) onCreate$lambda$12$lambda$11$lambda$10$lambda$32).getUri()), "Send Email"));
            }
            String userId = assetTransferActivity.getUserId();
            ComposerKt.sourceInformationMarkerStart(composer, -847048772, "CC(remember):AssetTransferActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(assetTransferActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4;
                        onCreate$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4 = AssetTransferActivity.onCreate$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4(AssetTransferActivity.this);
                        return onCreate$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -847046807, "CC(remember):AssetTransferActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(assetTransferActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                        onCreate$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 = AssetTransferActivity.onCreate$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(AssetTransferActivity.this);
                        return onCreate$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -847035618, "CC(remember):AssetTransferActivity.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(assetTransferActivity);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        onCreate$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = AssetTransferActivity.onCreate$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(AssetTransferActivity.this, (AssetTransferAction) obj);
                        return onCreate$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AssetTransferActivityKt.AssetTransferScreen(userId, function0, function02, (Function1) rememberedValue3, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4(AssetTransferActivity assetTransferActivity) {
        assetTransferActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(AssetTransferActivity assetTransferActivity) {
        AppRouter.navigateTo$default(assetTransferActivity.getAppRouter(), assetTransferActivity, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Generic, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(AssetTransferActivity assetTransferActivity, AssetTransferAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        assetTransferActivity.getViewModel().onAction(it);
        return Unit.INSTANCE;
    }

    private static final AssetTransferEvent onCreate$lambda$12$lambda$11$lambda$10$lambda$3(State<? extends AssetTransferEvent> state) {
        return state.getValue();
    }
}
