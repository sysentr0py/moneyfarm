package com.moneyfarm.sections.dashboard.shared.utils;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: ToolbarUtils.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\b\u0003\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u00052\b\b\u0003\u0010\t\u001a\u00020\n¨\u0006\f²\u0006\f\u0010\r\u001a\u0004\u0018\u00010\bX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/ToolbarUtils;", "", "<init>", "()V", "setupForLogo", "Landroidx/appcompat/widget/Toolbar;", "packageFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/domain/entities/user/UserEntity$CustomerPackage;", "bgRes", "", "setupForTitle", "app_playStoreRelease", "state"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ToolbarUtils {
    public static final int $stable = 0;
    public static final ToolbarUtils INSTANCE = new ToolbarUtils();

    /* compiled from: ToolbarUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackageType.values().length];
            try {
                iArr[PackageType.Core.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageType.Premium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageType.Private.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageType.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ToolbarUtils() {
    }

    public static /* synthetic */ Toolbar setupForLogo$default(ToolbarUtils toolbarUtils, Toolbar toolbar, StateFlow stateFlow, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = R.drawable.toolbar_bg;
        }
        return toolbarUtils.setupForLogo(toolbar, stateFlow, i);
    }

    public final Toolbar setupForLogo(Toolbar toolbar, final StateFlow<UserEntity.CustomerPackage> packageFlow, int i) {
        Intrinsics.checkNotNullParameter(packageFlow, "packageFlow");
        if (toolbar != null) {
            toolbar.setBackgroundResource(i);
            toolbar.getMenu().clear();
            View findViewById = toolbar.findViewById(R.id.toolbarIconWrapper);
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            ImageView imageView = (ImageView) toolbar.findViewById(R.id.moneyfarm_icon);
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.AccentBaseSecondaryStrong));
            DeveloperOptionsActivity.INSTANCE.setup(imageView);
            ((ComposeView) toolbar.findViewById(R.id.user_package)).setContent(ComposableLambdaKt.composableLambdaInstance(-1873978359, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = ToolbarUtils.setupForLogo$lambda$8$lambda$6(StateFlow.this, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }));
            int dimensionPixelSize = toolbar.getResources().getDimensionPixelSize(R.dimen.CommonMargin0);
            toolbar.setContentInsetsAbsolute(dimensionPixelSize, dimensionPixelSize);
        }
        return toolbar;
    }

    public static final Unit setupForLogo$lambda$8$lambda$6(StateFlow stateFlow, Composer composer, int i) {
        PackageType customerPackage;
        ComposerKt.sourceInformation(composer, "C39@1795L29:ToolbarUtils.kt#b4b7a5");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1873978359, i, -1, "com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils.setupForLogo.<anonymous>.<anonymous> (ToolbarUtils.kt:39)");
            }
            UserEntity.CustomerPackage customerPackage2 = setupForLogo$lambda$8$lambda$6$lambda$1(FlowExtKt.collectAsStateWithLifecycle(stateFlow, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7));
            final PackageType packageType = null;
            if (customerPackage2 != null && (customerPackage = customerPackage2.getCustomerPackage()) != null && customerPackage != PackageType.Undefined && FeatureProviders.INSTANCE.isEnabled(new Feature.Pricing2025ActivePackage())) {
                packageType = customerPackage;
            }
            if (packageType == null) {
                composer.startReplaceGroup(-1704094701);
            } else {
                composer.startReplaceGroup(-1704094700);
                ComposerKt.sourceInformation(composer, "*44@2068L919,44@2053L934");
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1627768840, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit;
                        unit = ToolbarUtils.setupForLogo$lambda$8$lambda$6$lambda$5$lambda$4(PackageType.this, (Composer) obj, ((Integer) obj2).intValue());
                        return unit;
                    }
                }, composer, 54), composer, 24576, 15);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit setupForLogo$lambda$8$lambda$6$lambda$5$lambda$4(final PackageType packageType, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2282L657,45@2100L865:ToolbarUtils.kt#b4b7a5");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1627768840, i, -1, "com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils.setupForLogo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToolbarUtils.kt:45)");
            }
            MfTag.INSTANCE.WithText(MfTag.Style.Tip, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), null, ComposableLambdaKt.rememberComposableLambda(-129275797, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = ToolbarUtils.setupForLogo$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3(PackageType.this, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, (MfTag.$stable << 12) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit setupForLogo$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3(PackageType packageType, Composer composer, int i) {
        String m12700smithersCeaDx_A;
        ComposerKt.sourceInformation(composer, "C49@2316L593:ToolbarUtils.kt#b4b7a5");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-129275797, i, -1, "com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils.setupForLogo.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToolbarUtils.kt:49)");
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[packageType.ordinal()];
            if (i2 == 1) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14496getPackagesCoreJxLJQgU(), new MfSParam[0]);
            } else if (i2 == 2) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14534getPackagesPremiumJxLJQgU(), new MfSParam[0]);
            } else if (i2 == 3) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14535getPackagesPrivateJxLJQgU(), new MfSParam[0]);
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m12700smithersCeaDx_A = "";
            }
            TextKt.m2626Text4IGK_g(m12700smithersCeaDx_A, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Toolbar setupForTitle$default(ToolbarUtils toolbarUtils, Toolbar toolbar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = R.drawable.toolbar_bg;
        }
        return toolbarUtils.setupForTitle(toolbar, i);
    }

    public final Toolbar setupForTitle(Toolbar toolbar, int i) {
        if (toolbar != null) {
            toolbar.setBackgroundResource(i);
            toolbar.getMenu().clear();
            View findViewById = toolbar.findViewById(R.id.toolbarIconWrapper);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            int dimensionPixelSize = toolbar.getResources().getDimensionPixelSize(R.dimen.CommonMargin24);
            toolbar.setContentInsetsAbsolute(dimensionPixelSize, dimensionPixelSize);
        }
        return toolbar;
    }

    private static final UserEntity.CustomerPackage setupForLogo$lambda$8$lambda$6$lambda$1(State<UserEntity.CustomerPackage> state) {
        return state.getValue();
    }
}
