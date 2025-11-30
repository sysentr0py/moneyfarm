package com.moneyfarm.sections.instrument.discovery;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.IntentCompat;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: XODiscoveryParentActivity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u0011X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "viewModel$delegate", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryParentActivity extends MfAbsPinActivity implements ITrackableScreen {
    public static final String PARAM_ASSET_TYPE = "PARAM_ASSET_TYPE";
    public static final String PARAM_LAUNCH_ACTION = "PARAM_COLLECTION_ID";
    public static final String PARAM_PORTFOLIO_ID = "PARAM_PORTFOLIO_ID";
    public static final String PARAM_PRODUCT = "PARAM_PRODUCT";
    private final boolean edgeToEdgeContent;
    private final boolean restoreSavedInstanceState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public XODiscoveryParentActivity() {
        final XODiscoveryParentActivity xODiscoveryParentActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = xODiscoveryParentActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), qualifier, objArr);
            }
        });
        final XODiscoveryParentActivity xODiscoveryParentActivity2 = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = XODiscoveryParentActivity.viewModel_delegate$lambda$0(XODiscoveryParentActivity.this);
                return viewModel_delegate$lambda$0;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<XODiscoveryParentViewModel>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final XODiscoveryParentViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = objArr2;
                Function0 function02 = objArr3;
                Function0 function03 = function0;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(XODiscoveryParentViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function03, 4, null);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    private final XODiscoveryParentViewModel getViewModel() {
        return (XODiscoveryParentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(XODiscoveryParentActivity xODiscoveryParentActivity) {
        Companion companion = INSTANCE;
        Intent intent = xODiscoveryParentActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return ParametersHolderKt.parametersOf(companion.getRootNavArgs(intent));
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1156309331, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$2$lambda$1;
                onCreate$lambda$2$lambda$1 = XODiscoveryParentActivity.onCreate$lambda$2$lambda$1(XODiscoveryParentActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$2$lambda$1;
            }
        }));
        frameLayout.addView(composeView);
        getViewTracking().registerTracker(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2$lambda$1(XODiscoveryParentActivity xODiscoveryParentActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2388L44:XODiscoveryParentActivity.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156309331, i, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivity.onCreate.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:56)");
            }
            Companion companion = INSTANCE;
            Intent intent = xODiscoveryParentActivity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            XODiscoveryParentActivityKt.RootNavigation(companion.getLaunchMode(intent), xODiscoveryParentActivity.getViewModel(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Discover;
    }

    /* compiled from: XODiscoveryParentActivity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u001f\u0010\u0016\u001a\t\u0018\u00010\u0017¢\u0006\u0002\b\u0018*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d*\u00020\u00198FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentActivity$Companion;", "", "<init>", "()V", "PARAM_PRODUCT", "", "getPARAM_PRODUCT$annotations", XODiscoveryParentActivity.PARAM_ASSET_TYPE, "getPARAM_ASSET_TYPE$annotations", "PARAM_LAUNCH_ACTION", "getPARAM_LAUNCH_ACTION$annotations", "PARAM_PORTFOLIO_ID", "getPARAM_PORTFOLIO_ID$annotations", "launch", "", "context", "Landroid/content/Context;", "portfolioId", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "initialAssetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "Lorg/jspecify/annotations/Nullable;", "Landroid/content/Intent;", "getLaunchMode", "(Landroid/content/Intent;)Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "rootNavArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "getRootNavArgs$annotations", "(Landroid/content/Intent;)V", "getRootNavArgs", "(Landroid/content/Intent;)Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPARAM_ASSET_TYPE$annotations() {
        }

        public static /* synthetic */ void getPARAM_LAUNCH_ACTION$annotations() {
        }

        public static /* synthetic */ void getPARAM_PORTFOLIO_ID$annotations() {
        }

        public static /* synthetic */ void getPARAM_PRODUCT$annotations() {
        }

        public static /* synthetic */ void getRootNavArgs$annotations(Intent intent) {
        }

        private Companion() {
        }

        public final void launch(Context context, String portfolioId, XOProductEntity product, AssetTypeEntity initialAssetType, XODiscoveryRootArgs.LaunchMode launchMode) {
            Intrinsics.checkNotNullParameter(product, "product");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) XODiscoveryParentActivity.class).putExtra("PARAM_PRODUCT", product).putExtra(XODiscoveryParentActivity.PARAM_ASSET_TYPE, initialAssetType).putExtra(XODiscoveryParentActivity.PARAM_LAUNCH_ACTION, launchMode).putExtra("PARAM_PORTFOLIO_ID", portfolioId));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final XODiscoveryRootArgs.LaunchMode getLaunchMode(Intent intent) {
            return (XODiscoveryRootArgs.LaunchMode) IntentCompat.getParcelableExtra(intent, XODiscoveryParentActivity.PARAM_LAUNCH_ACTION, XODiscoveryRootArgs.LaunchMode.class);
        }

        public final XODiscoveryRootArgs getRootNavArgs(Intent intent) {
            Object obj;
            Object obj2;
            Intrinsics.checkNotNullParameter(intent, "<this>");
            String stringExtra = intent.getStringExtra("PARAM_PORTFOLIO_ID");
            if (Build.VERSION.SDK_INT >= 33) {
                obj = intent.getSerializableExtra("PARAM_PRODUCT", XOProductEntity.class);
            } else {
                Object serializableExtra = intent.getSerializableExtra("PARAM_PRODUCT");
                if (!(serializableExtra instanceof XOProductEntity)) {
                    serializableExtra = null;
                }
                obj = (Serializable) ((XOProductEntity) serializableExtra);
            }
            if (obj != null) {
                XOProductEntity xOProductEntity = (XOProductEntity) obj;
                if (Build.VERSION.SDK_INT >= 33) {
                    obj2 = intent.getSerializableExtra(XODiscoveryParentActivity.PARAM_ASSET_TYPE, AssetTypeEntity.class);
                } else {
                    Object serializableExtra2 = intent.getSerializableExtra(XODiscoveryParentActivity.PARAM_ASSET_TYPE);
                    obj2 = (Serializable) ((AssetTypeEntity) (serializableExtra2 instanceof AssetTypeEntity ? serializableExtra2 : null));
                }
                return new XODiscoveryRootArgs(stringExtra, xOProductEntity, (AssetTypeEntity) obj2, getLaunchMode(intent));
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
    }
}
