package com.moneyfarm.composeext.navigation;

import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import androidx.navigation.compose.NavHostKt;
import androidx.profileinstaller.ProfileVerifier;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* compiled from: MfNavHost.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ay\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\u001d\b\u0002\u0010\f\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"MfNavHost", "", "navController", "Landroidx/navigation/NavHostController;", "startDestination", "", "modifier", "Landroidx/compose/ui/Modifier;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "route", "Lkotlin/reflect/KClass;", "typeMap", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/NavType;", "Lkotlin/jvm/JvmSuppressWildcards;", "builder", "Lkotlin/Function1;", "Landroidx/navigation/NavGraphBuilder;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/navigation/NavHostController;Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "compose-ext_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class MfNavHostKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfNavHost$lambda$0(NavHostController navHostController, Object obj, Modifier modifier, Alignment alignment, KClass kClass, Map map, Function1 function1, int i, int i2, Composer composer, int i3) {
        MfNavHost(navHostController, obj, modifier, alignment, kClass, map, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MfNavHost(final NavHostController navController, final Object startDestination, Modifier modifier, Alignment alignment, KClass<?> kClass, Map<KType, NavType<?>> map, final Function1<? super NavGraphBuilder, Unit> builder, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Alignment alignment2;
        int i5;
        KClass<?> kClass2;
        int i6;
        Map<KType, NavType<?>> map2;
        final Modifier modifier3;
        final Alignment alignment3;
        final KClass<?> kClass3;
        final Map<KType, NavType<?>> map3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(startDestination, "startDestination");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Composer startRestartGroup = composer.startRestartGroup(-297232141);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfNavHost)N(navController,startDestination,modifier,contentAlignment,route,typeMap,builder)41@1720L468:MfNavHost.kt#sk27ji");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(startDestination) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                alignment2 = alignment;
                i3 |= startRestartGroup.changed(alignment2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    kClass2 = kClass;
                    i3 |= startRestartGroup.changedInstance(kClass2) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((196608 & i) == 0) {
                        map2 = map;
                        i3 |= startRestartGroup.changedInstance(map2) ? 131072 : 65536;
                        if ((1572864 & i) == 0) {
                            i3 |= startRestartGroup.changedInstance(builder) ? 1048576 : 524288;
                        }
                        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                            startRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            alignment3 = alignment2;
                            kClass3 = kClass2;
                            map3 = map2;
                        } else {
                            Modifier modifier4 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                            Alignment topStart = i4 != 0 ? Alignment.INSTANCE.getTopStart() : alignment2;
                            if (i5 != 0) {
                                kClass2 = null;
                            }
                            Map<KType, NavType<?>> emptyMap = i6 != 0 ? MapsKt.emptyMap() : map2;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-297232141, i3, -1, "com.moneyfarm.composeext.navigation.MfNavHost (MfNavHost.kt:41)");
                            }
                            Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition> enterTransition = MfNavigationAnimation.INSTANCE.getEnterTransition();
                            Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition> exitTransition = MfNavigationAnimation.INSTANCE.getExitTransition();
                            Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition> popEnterTransition = MfNavigationAnimation.INSTANCE.getPopEnterTransition();
                            Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition> popExitTransition = MfNavigationAnimation.INSTANCE.getPopExitTransition();
                            int i8 = (i3 & 14) | 920125440 | (i3 & b.p) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3);
                            int i9 = (i3 >> 15) & b.p;
                            KClass<?> kClass4 = kClass2;
                            NavHostKt.NavHost(navController, startDestination, modifier4, topStart, kClass4, emptyMap, enterTransition, exitTransition, popEnterTransition, popExitTransition, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, builder, startRestartGroup, i8, i9, 1024);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            map3 = emptyMap;
                            kClass3 = kClass4;
                            alignment3 = topStart;
                            modifier3 = modifier4;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.MfNavHostKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MfNavHost$lambda$0;
                                    MfNavHost$lambda$0 = MfNavHostKt.MfNavHost$lambda$0(NavHostController.this, startDestination, modifier3, alignment3, kClass3, map3, builder, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return MfNavHost$lambda$0;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    map2 = map;
                    if ((1572864 & i) == 0) {
                    }
                    if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                kClass2 = kClass;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                map2 = map;
                if ((1572864 & i) == 0) {
                }
                if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            alignment2 = alignment;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            kClass2 = kClass;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            map2 = map;
            if ((1572864 & i) == 0) {
            }
            if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        alignment2 = alignment;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        kClass2 = kClass;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        map2 = map;
        if ((1572864 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }
}
