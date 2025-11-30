package com.moneyfarm.sections.contacts.consultant;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardListItem;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.contacts.consultant.ConsultantCard;
import com.moneyfarm.ui.models.ImageModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.lang3.StringUtils;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ConsultantCard.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000f\u001a%\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a5\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000f\u001a%\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001e\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001e\u001a\r\u0010 \u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001e\u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001e\u001a\r\u0010\"\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001e¨\u0006#²\u0006\n\u0010$\u001a\u00020\bX\u008a\u0084\u0002"}, d2 = {"ConsultantCard", "", "packageType", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "(Lcom/moneyfarm/domain/entities/packages/PackageType;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/MviViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/compose/runtime/Composer;II)V", "ConsultantCardLoading", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ConsultantCardHeading", "ConsultantCardAwaitingAssignment", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ConsultantCardConsultantAssigned", "context", "Landroid/content/Context;", "consultant", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "(Landroid/content/Context;Lcom/moneyfarm/domain/entities/user/ConsultantEntity;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ConsultantCardUpsellNoCta", "ConsultantCardUpsell", "ConsultantCard_Loading_Preview", "(Landroidx/compose/runtime/Composer;I)V", "ConsultantCard_NotAssigned_Preview", "ConsultantCard_Assigned_Preview", "ConsultantCard_Default_Preview", "ConsultantCard_NoConsultant_Preview", "app_playStoreRelease", "uiState"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ConsultantCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard$lambda$11(PackageType packageType, Modifier modifier, MviViewModel mviViewModel, AppRouter appRouter, int i, int i2, Composer composer, int i3) {
        ConsultantCard(packageType, modifier, mviViewModel, appRouter, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCardAwaitingAssignment$lambda$15(Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        ConsultantCardAwaitingAssignment(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCardConsultantAssigned$lambda$16(Context context, ConsultantEntity consultantEntity, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        ConsultantCardConsultantAssigned(context, consultantEntity, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCardHeading$lambda$14(Modifier modifier, int i, int i2, Composer composer, int i3) {
        ConsultantCardHeading(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCardLoading$lambda$13(Modifier modifier, int i, int i2, Composer composer, int i3) {
        ConsultantCardLoading(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCardUpsell$lambda$18(Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        ConsultantCardUpsell(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCardUpsellNoCta$lambda$17(Modifier modifier, int i, int i2, Composer composer, int i3) {
        ConsultantCardUpsellNoCta(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard_Assigned_Preview$lambda$21(int i, Composer composer, int i2) {
        ConsultantCard_Assigned_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard_Default_Preview$lambda$22(int i, Composer composer, int i2) {
        ConsultantCard_Default_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard_Loading_Preview$lambda$19(int i, Composer composer, int i2) {
        ConsultantCard_Loading_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard_NoConsultant_Preview$lambda$23(int i, Composer composer, int i2) {
        ConsultantCard_NoConsultant_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard_NotAssigned_Preview$lambda$20(int i, Composer composer, int i2) {
        ConsultantCard_NotAssigned_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0133, code lost:
    
        if (r9 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ConsultantCard(final PackageType packageType, Modifier modifier, MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel, AppRouter appRouter, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel2;
        AppRouter appRouter2;
        final Modifier modifier3;
        final MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel3;
        final AppRouter appRouter3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel4;
        int i4;
        final MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel5;
        AppRouter appRouter4;
        Object obj;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Composer startRestartGroup = composer.startRestartGroup(631099440);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCard)N(packageType,modifier,viewModel,appRouter)50@2216L16,51@2264L7,54@2351L120,54@2309L162,60@2505L93,60@2477L121:ConsultantCard.kt#ykkbaz");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(packageType.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    mviViewModel2 = mviViewModel;
                    if (startRestartGroup.changedInstance(mviViewModel2)) {
                        i6 = 256;
                        i3 |= i6;
                    }
                } else {
                    mviViewModel2 = mviViewModel;
                }
                i6 = 128;
                i3 |= i6;
            } else {
                mviViewModel2 = mviViewModel;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    appRouter2 = appRouter;
                    if (startRestartGroup.changedInstance(appRouter2)) {
                        i5 = 2048;
                        i3 |= i5;
                    }
                } else {
                    appRouter2 = appRouter;
                }
                i5 = 1024;
                i3 |= i5;
            } else {
                appRouter2 = appRouter;
            }
            if (!startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "47@2094L40,48@2164L12");
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    companion = modifier2;
                    appRouter4 = appRouter2;
                    i4 = i3;
                    mviViewModel5 = mviViewModel2;
                } else {
                    companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 4) != 0) {
                        startRestartGroup.startReplaceableGroup(-924953623);
                        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ConsultantCardViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(startRestartGroup, 0), null);
                        startRestartGroup.endReplaceableGroup();
                        mviViewModel4 = (MviViewModel) resolveViewModel;
                        i3 &= -897;
                    } else {
                        mviViewModel4 = mviViewModel2;
                    }
                    if ((i2 & 8) != 0) {
                        startRestartGroup.startReplaceableGroup(-1168520582);
                        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                        startRestartGroup.startReplaceableGroup(855682618);
                        boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (!changed) {
                            obj = rememberedValue;
                        }
                        Object obj2 = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                        startRestartGroup.updateRememberedValue(obj2);
                        obj = obj2;
                        startRestartGroup.endReplaceableGroup();
                        startRestartGroup.endReplaceableGroup();
                        MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel6 = mviViewModel4;
                        i4 = i3 & (-7169);
                        mviViewModel5 = mviViewModel6;
                        appRouter4 = (AppRouter) obj;
                    } else {
                        MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel7 = mviViewModel4;
                        i4 = i3;
                        mviViewModel5 = mviViewModel7;
                        appRouter4 = appRouter2;
                    }
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(631099440, i4, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCard (ConsultantCard.kt:49)");
                }
                State collectAsState = SnapshotStateKt.collectAsState(mviViewModel5.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Context context = (Context) consume;
                Flow<AppRoute.RouteTo> navigationEvent = mviViewModel5.getNavigationEvent();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 896187656, "CC(remember):ConsultantCard.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(mviViewModel5) | startRestartGroup.changedInstance(appRouter4) | startRestartGroup.changedInstance(context);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = (Function2) new ConsultantCardKt$ConsultantCard$1$1(mviViewModel5, appRouter4, context, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(navigationEvent, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 896192557, "CC(remember):ConsultantCard.kt#9igjgp");
                int i8 = i4 & 14;
                boolean changedInstance2 = (i8 == 4) | startRestartGroup.changedInstance(mviViewModel5);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = (Function2) new ConsultantCardKt$ConsultantCard$2$1(mviViewModel5, packageType, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(packageType, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, i8);
                ConsultantCard.State ConsultantCard$lambda$0 = ConsultantCard$lambda$0(collectAsState);
                if (ConsultantCard$lambda$0 instanceof ConsultantCard.State.Loading) {
                    startRestartGroup.startReplaceGroup(896197631);
                    ComposerKt.sourceInformation(startRestartGroup, "65@2664L79");
                    ConsultantCardLoading(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), startRestartGroup, 0, 0);
                    startRestartGroup.endReplaceGroup();
                } else if (Intrinsics.areEqual(ConsultantCard$lambda$0, ConsultantCard.State.AwaitingAssignment.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(896202207);
                    ComposerKt.sourceInformation(startRestartGroup, "69@2796L431");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1186831952, "C73@2949L23,76@3084L133,74@2985L232:ConsultantCard.kt#ykkbaz");
                    ConsultantCardHeading(null, startRestartGroup, 0, 1);
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1562309740, "CC(remember):ConsultantCard.kt#9igjgp");
                    boolean changedInstance3 = startRestartGroup.changedInstance(mviViewModel5);
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ConsultantCard$lambda$5$lambda$4$lambda$3;
                                ConsultantCard$lambda$5$lambda$4$lambda$3 = ConsultantCardKt.ConsultantCard$lambda$5$lambda$4$lambda$3(MviViewModel.this);
                                return ConsultantCard$lambda$5$lambda$4$lambda$3;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ConsultantCardAwaitingAssignment(fillMaxWidth$default2, (Function0) rememberedValue4, startRestartGroup, 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endReplaceGroup();
                } else if (ConsultantCard$lambda$0 instanceof ConsultantCard.State.ConsultantAssigned) {
                    startRestartGroup.startReplaceGroup(896217920);
                    ComposerKt.sourceInformation(startRestartGroup, "81@3283L560");
                    Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default3);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor2);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2142568528, "C85@3436L23,90@3700L133,86@3472L361:ConsultantCard.kt#ykkbaz");
                    ConsultantCardHeading(null, startRestartGroup, 0, 1);
                    Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ConsultantCard.State ConsultantCard$lambda$02 = ConsultantCard$lambda$0(collectAsState);
                    Intrinsics.checkNotNull(ConsultantCard$lambda$02, "null cannot be cast to non-null type com.moneyfarm.sections.contacts.consultant.ConsultantCard.State.ConsultantAssigned");
                    ConsultantEntity consultant = ((ConsultantCard.State.ConsultantAssigned) ConsultantCard$lambda$02).getConsultant();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 900724395, "CC(remember):ConsultantCard.kt#9igjgp");
                    boolean changedInstance4 = startRestartGroup.changedInstance(mviViewModel5);
                    Object rememberedValue5 = startRestartGroup.rememberedValue();
                    if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ConsultantCard$lambda$8$lambda$7$lambda$6;
                                ConsultantCard$lambda$8$lambda$7$lambda$6 = ConsultantCardKt.ConsultantCard$lambda$8$lambda$7$lambda$6(MviViewModel.this);
                                return ConsultantCard$lambda$8$lambda$7$lambda$6;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ConsultantCardConsultantAssigned(context, consultant, fillMaxWidth$default4, (Function0) rememberedValue5, startRestartGroup, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endReplaceGroup();
                } else if (Intrinsics.areEqual(ConsultantCard$lambda$0, ConsultantCard.State.UpsellNoCta.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(896236835);
                    ComposerKt.sourceInformation(startRestartGroup, "95@3889L83");
                    ConsultantCardUpsellNoCta(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), startRestartGroup, 0, 0);
                    startRestartGroup.endReplaceGroup();
                } else if (Intrinsics.areEqual(ConsultantCard$lambda$0, ConsultantCard.State.Upsell.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(896240934);
                    ComposerKt.sourceInformation(startRestartGroup, "101@4092L135,99@4013L214");
                    Modifier fillMaxWidth$default5 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 896243383, "CC(remember):ConsultantCard.kt#9igjgp");
                    boolean changedInstance5 = startRestartGroup.changedInstance(mviViewModel5);
                    Object rememberedValue6 = startRestartGroup.rememberedValue();
                    if (changedInstance5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ConsultantCard$lambda$10$lambda$9;
                                ConsultantCard$lambda$10$lambda$9 = ConsultantCardKt.ConsultantCard$lambda$10$lambda$9(MviViewModel.this);
                                return ConsultantCard$lambda$10$lambda$9;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ConsultantCardUpsell(fillMaxWidth$default5, (Function0) rememberedValue6, startRestartGroup, 0, 0);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!Intrinsics.areEqual(ConsultantCard$lambda$0, ConsultantCard.State.Empty.INSTANCE)) {
                        startRestartGroup.startReplaceGroup(896197305);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(896248852);
                    startRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mviViewModel3 = mviViewModel5;
                modifier3 = companion;
                appRouter3 = appRouter4;
            } else {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                mviViewModel3 = mviViewModel2;
                appRouter3 = appRouter2;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit ConsultantCard$lambda$11;
                        ConsultantCard$lambda$11 = ConsultantCardKt.ConsultantCard$lambda$11(PackageType.this, modifier3, mviViewModel3, appRouter3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                        return ConsultantCard$lambda$11;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard$lambda$5$lambda$4$lambda$3(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new ConsultantCard.UserIntent.ShowConsultantInfo(ContactUsBottomSheet.Holder.Generic));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard$lambda$8$lambda$7$lambda$6(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new ConsultantCard.UserIntent.ShowConsultantInfo(ContactUsBottomSheet.Holder.Generic));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsultantCard$lambda$10$lambda$9(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new ConsultantCard.UserIntent.ShowConsultantInfo(ContactUsBottomSheet.Holder.UpgradeWealthTier));
        return Unit.INSTANCE;
    }

    public static final void ConsultantCardLoading(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1510151120);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCardLoading)N(modifier)111@4356L194:ConsultantCard.kt#ykkbaz");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1510151120, i3, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCardLoading (ConsultantCard.kt:110)");
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -624097137, "C115@4450L94:ConsultantCard.kt#ykkbaz");
            ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0L, 0.0f, 0L, 0, startRestartGroup, 0, 30);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCardLoading$lambda$13;
                    ConsultantCardLoading$lambda$13 = ConsultantCardKt.ConsultantCardLoading$lambda$13(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCardLoading$lambda$13;
                }
            });
        }
    }

    public static final void ConsultantCardHeading(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(300966294);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCardHeading)N(modifier)125@4693L7,126@4786L10,127@4832L6,123@4629L234:ConsultantCard.kt#ykkbaz");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(300966294, i3, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCardHeading (ConsultantCard.kt:122)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14525getPackagesPageConsultantTitleJxLJQgU(), new MfSParam[0]), companion, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), composer2, (i3 << 3) & b.p, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCardHeading$lambda$14;
                    ConsultantCardHeading$lambda$14 = ConsultantCardKt.ConsultantCardHeading$lambda$14(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCardHeading$lambda$14;
                }
            });
        }
    }

    public static final void ConsultantCardAwaitingAssignment(Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-493261101);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCardAwaitingAssignment)N(modifier,onClick)133@4997L7,134@5009L434:ConsultantCard.kt#ykkbaz");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-493261101, i3, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCardAwaitingAssignment (ConsultantCard.kt:132)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            ActionCardKt.ActionCard(companion, new ActionCardInteraction.Link(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14511getPackagesPageConsultantCardPendingCtaJxLJQgU(), new MfSParam[0]), onClick), new ActionCardImage.Left(Illustration.Url.m11305boximpl(Illustration.Url.m11306constructorimpl("")), false, 2, null), new ActionCardTitle.Medium(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14513getPackagesPageConsultantCardPendingTitleJxLJQgU(), new MfSParam[0]), false, 2, null), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14512getPackagesPageConsultantCardPendingSubtitleJxLJQgU(), new MfSParam[0]), null, null, null, null, startRestartGroup, i3 & 14, 480);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCardAwaitingAssignment$lambda$15;
                    ConsultantCardAwaitingAssignment$lambda$15 = ConsultantCardKt.ConsultantCardAwaitingAssignment$lambda$15(Modifier.this, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCardAwaitingAssignment$lambda$15;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ConsultantCardConsultantAssigned(final Context context, final ConsultantEntity consultant, Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consultant, "consultant");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(458220478);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCardConsultantAssigned)N(context,consultant,modifier,onClick)158@6154L7,145@5602L650:ConsultantCard.kt#ykkbaz");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(context) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(consultant) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(458220478, i3, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCardConsultantAssigned (ConsultantCard.kt:144)");
                }
                ActionCardImage.Left left = new ActionCardImage.Left(Illustration.Url.m11305boximpl(Illustration.Url.m11306constructorimpl(ImageModel.INSTANCE.m21347cdnImageWithId9g3H42I(context, MfSSmithersKey.INSTANCE.m12987getAdvisorsAdvisorImagePathJxLJQgU(), consultant.getId().toString()))), false, 2, null);
                ActionCardTitle.Medium medium = new ActionCardTitle.Medium(consultant.getName() + StringUtils.SPACE + consultant.getSurname(), false, 2, null);
                String jobTitle = consultant.getJobTitle();
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier modifier4 = companion;
                ActionCardKt.ActionCard(modifier4, new ActionCardInteraction.Link(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14509getPackagesPageConsultantCardConsultantCtaJxLJQgU(), new MfSParam[0]), onClick), left, medium, jobTitle, null, null, null, null, startRestartGroup, (i3 >> 6) & 14, 480);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ConsultantCardConsultantAssigned$lambda$16;
                        ConsultantCardConsultantAssigned$lambda$16 = ConsultantCardKt.ConsultantCardConsultantAssigned$lambda$16(context, consultant, modifier3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ConsultantCardConsultantAssigned$lambda$16;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ConsultantCardUpsellNoCta(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(-987163594);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCardUpsellNoCta)N(modifier)164@6358L7,165@6370L777:ConsultantCard.kt#ykkbaz");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987163594, i3, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCardUpsellNoCta (ConsultantCard.kt:163)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            ActionCardKt.ActionCard(companion, null, new ActionCardImage.Right(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.ic_consultant)), false, 2, null), new ActionCardTitle.Medium(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14518getPackagesPageConsultantCardStaticTitleJxLJQgU(), new MfSParam[0]), false, 2, null), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14517getPackagesPageConsultantCardStaticSubtitleJxLJQgU(), new MfSParam[0]), null, CollectionsKt.listOf((Object[]) new ActionCardListItem[]{new ActionCardListItem(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14514getPackagesPageConsultantCardStaticBullets1TextJxLJQgU(), new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null), new ActionCardListItem(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14515getPackagesPageConsultantCardStaticBullets2TextJxLJQgU(), new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null), new ActionCardListItem(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14516getPackagesPageConsultantCardStaticBullets3TextJxLJQgU(), new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null)}), null, null, startRestartGroup, (i3 & 14) | (ActionCardListItem.$stable << 18), 418);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCardUpsellNoCta$lambda$17;
                    ConsultantCardUpsellNoCta$lambda$17 = ConsultantCardKt.ConsultantCardUpsellNoCta$lambda$17(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCardUpsellNoCta$lambda$17;
                }
            });
        }
    }

    public static final void ConsultantCardUpsell(Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1661810439);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCardUpsell)N(modifier,onClick)180@7269L7,181@7281L910:ConsultantCard.kt#ykkbaz");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1661810439, i3, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCardUpsell (ConsultantCard.kt:179)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            ActionCardKt.ActionCard(companion, new ActionCardInteraction.Cta(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14522getPackagesPageConsultantCardUpsellCtaJxLJQgU(), new MfSParam[0]), onClick), new ActionCardImage.Right(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.ic_consultant)), false, 2, null), new ActionCardTitle.Medium(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14524getPackagesPageConsultantCardUpsellTitleJxLJQgU(), new MfSParam[0]), false, 2, null), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14523getPackagesPageConsultantCardUpsellSubtitleJxLJQgU(), new MfSParam[0]), null, CollectionsKt.listOf((Object[]) new ActionCardListItem[]{new ActionCardListItem(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14519getPackagesPageConsultantCardUpsellBullets1TextJxLJQgU(), new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null), new ActionCardListItem(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14520getPackagesPageConsultantCardUpsellBullets2TextJxLJQgU(), new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null), new ActionCardListItem(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14521getPackagesPageConsultantCardUpsellBullets3TextJxLJQgU(), new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null)}), null, null, startRestartGroup, (i3 & 14) | (ActionCardListItem.$stable << 18), TypedValues.CycleType.TYPE_PATH_ROTATE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCardUpsell$lambda$18;
                    ConsultantCardUpsell$lambda$18 = ConsultantCardKt.ConsultantCardUpsell$lambda$18(Modifier.this, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCardUpsell$lambda$18;
                }
            });
        }
    }

    public static final void ConsultantCard_Loading_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1561718493);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCard_Loading_Preview)199@8318L246:ConsultantCard.kt#ykkbaz");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1561718493, i, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCard_Loading_Preview (ConsultantCard.kt:198)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$ConsultantCardKt.INSTANCE.m18521getLambda$1194169760$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCard_Loading_Preview$lambda$19;
                    ConsultantCard_Loading_Preview$lambda$19 = ConsultantCardKt.ConsultantCard_Loading_Preview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCard_Loading_Preview$lambda$19;
                }
            });
        }
    }

    public static final void ConsultantCard_NotAssigned_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1696489432);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCard_NotAssigned_Preview)214@8695L257:ConsultantCard.kt#ykkbaz");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1696489432, i, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCard_NotAssigned_Preview (ConsultantCard.kt:213)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$ConsultantCardKt.INSTANCE.getLambda$1716589285$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCard_NotAssigned_Preview$lambda$20;
                    ConsultantCard_NotAssigned_Preview$lambda$20 = ConsultantCardKt.ConsultantCard_NotAssigned_Preview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCard_NotAssigned_Preview$lambda$20;
                }
            });
        }
    }

    public static final void ConsultantCard_Assigned_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1284994559);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCard_Assigned_Preview)229@9080L704:ConsultantCard.kt#ykkbaz");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1284994559, i, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCard_Assigned_Preview (ConsultantCard.kt:228)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$ConsultantCardKt.INSTANCE.getLambda$1519081572$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCard_Assigned_Preview$lambda$21;
                    ConsultantCard_Assigned_Preview$lambda$21 = ConsultantCardKt.ConsultantCard_Assigned_Preview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCard_Assigned_Preview$lambda$21;
                }
            });
        }
    }

    public static final void ConsultantCard_Default_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1571378776);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCard_Default_Preview)254@9911L250:ConsultantCard.kt#ykkbaz");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1571378776, i, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCard_Default_Preview (ConsultantCard.kt:253)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$ConsultantCardKt.INSTANCE.m18522getLambda$1203830043$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCard_Default_Preview$lambda$22;
                    ConsultantCard_Default_Preview$lambda$22 = ConsultantCardKt.ConsultantCard_Default_Preview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCard_Default_Preview$lambda$22;
                }
            });
        }
    }

    public static final void ConsultantCard_NoConsultant_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-384951985);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsultantCard_NoConsultant_Preview)269@10293L245:ConsultantCard.kt#ykkbaz");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-384951985, i, -1, "com.moneyfarm.sections.contacts.consultant.ConsultantCard_NoConsultant_Preview (ConsultantCard.kt:268)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$ConsultantCardKt.INSTANCE.m18523getLambda$1953694158$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConsultantCard_NoConsultant_Preview$lambda$23;
                    ConsultantCard_NoConsultant_Preview$lambda$23 = ConsultantCardKt.ConsultantCard_NoConsultant_Preview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConsultantCard_NoConsultant_Preview$lambda$23;
                }
            });
        }
    }

    private static final ConsultantCard.State ConsultantCard$lambda$0(State<? extends ConsultantCard.State> state) {
        return state.getValue();
    }
}
