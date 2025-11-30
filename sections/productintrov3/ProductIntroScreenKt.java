package com.moneyfarm.sections.productintrov3;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.TextKt;
import androidx.compose.material.pullrefresh.PullRefreshIndicatorKt;
import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.material.pullrefresh.PullRefreshStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.BulletPointItem;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.ColoredAreaBorder;
import com.moneyfarm.ds.composables.ColoredAreaKt;
import com.moneyfarm.ds.composables.FAQListKt;
import com.moneyfarm.ds.composables.FeatureItem;
import com.moneyfarm.ds.composables.FeatureListItemKt;
import com.moneyfarm.ds.composables.InfoBarKt;
import com.moneyfarm.ds.composables.InfoBarStyle;
import com.moneyfarm.ds.composables.InfoMediumCardKt;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.utils.LayoutUtilsKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.productintrov3.model.ProductIntro;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: ProductIntroScreen.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a{\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"ProductIntroScreen", "", "toolbarTitle", "", "toolbarContactUsClick", "Lkotlin/Function0;", "infoBarText", "headerTitle", "headerIllustration", "", "sections", "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "primaryCta", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;", "secondaryCta", "ctaHint", "loading", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "sheetTitle", "sheetMarkdown"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$37(String str, Function0 function0, String str2, String str3, int i, List list, ProductIntro.CtaModel ctaModel, ProductIntro.CtaModel ctaModel2, String str4, boolean z, int i2, int i3, Composer composer, int i4) {
        ProductIntroScreen(str, function0, str2, str3, i, list, ctaModel, ctaModel2, str4, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProductIntroScreen(final String toolbarTitle, final Function0<Unit> function0, final String str, final String headerTitle, final int i, final List<? extends ProductIntro.Section> sections, ProductIntro.CtaModel ctaModel, ProductIntro.CtaModel ctaModel2, String str2, boolean z, Composer composer, final int i2, final int i3) {
        int i4;
        ProductIntro.CtaModel ctaModel3;
        int i5;
        ProductIntro.CtaModel ctaModel4;
        int i6;
        String str3;
        int i7;
        int i8;
        final ProductIntro.CtaModel ctaModel5;
        final ProductIntro.CtaModel ctaModel6;
        final boolean z2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Composer startRestartGroup = composer.startRestartGroup(527497914);
        ComposerKt.sourceInformation(startRestartGroup, "C(ProductIntroScreen)N(toolbarTitle,toolbarContactUsClick,infoBarText,headerTitle,headerIllustration,sections,primaryCta,secondaryCta,ctaHint,loading)83@3706L7,84@3730L24,85@3776L99,86@3898L31,87@3955L31,91@4091L2,89@4015L84,103@4398L1307,132@5712L16209,101@4316L17605:ProductIntroScreen.kt#guwn91");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(toolbarTitle) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changed(headerTitle) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= startRestartGroup.changed(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(sections) ? 131072 : 65536;
        }
        int i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            ctaModel3 = ctaModel;
            i4 |= startRestartGroup.changed(ctaModel3) ? 1048576 : 524288;
            i5 = i3 & 128;
            if (i5 == 0) {
                i4 |= 12582912;
            } else if ((12582912 & i2) == 0) {
                ctaModel4 = ctaModel2;
                i4 |= startRestartGroup.changed(ctaModel4) ? 8388608 : 4194304;
                i6 = i3 & 256;
                if (i6 != 0) {
                    i4 |= 100663296;
                    str3 = str2;
                } else {
                    str3 = str2;
                    if ((i2 & 100663296) == 0) {
                        i4 |= startRestartGroup.changed(str3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                }
                i7 = i3 & 512;
                if (i7 != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    i8 = i7;
                    i4 |= startRestartGroup.changed(z) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                    if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378, i4 & 1)) {
                        startRestartGroup.skipToGroupEnd();
                        ctaModel5 = ctaModel3;
                        ctaModel6 = ctaModel4;
                        z2 = z;
                    } else {
                        final ProductIntro.CtaModel ctaModel7 = i9 != 0 ? null : ctaModel3;
                        ProductIntro.CtaModel ctaModel8 = i5 != 0 ? null : ctaModel4;
                        if (i6 != 0) {
                            str3 = null;
                        }
                        boolean z3 = i8 == 0 ? z : false;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(527497914, i4, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen (ProductIntroScreen.kt:82)");
                        }
                        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localSmithers);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final SmithersContext smithersContext = (SmithersContext) consume;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 119375001, "CC(remember):ProductIntroScreen.kt#9igjgp");
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        final MutableState mutableState = (MutableState) rememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 119376825, "CC(remember):ProductIntroScreen.kt#9igjgp");
                        Object rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        final MutableState mutableState2 = (MutableState) rememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 119381148, "CC(remember):ProductIntroScreen.kt#9igjgp");
                        Object rememberedValue4 = startRestartGroup.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit;
                                    unit = Unit.INSTANCE;
                                    return unit;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final boolean z4 = z3;
                        final PullRefreshState m2656rememberPullRefreshStateUuyPYSY = PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(z4, (Function0) rememberedValue4, 0.0f, 0.0f, startRestartGroup, ((i4 >> 27) & 14) | 48, 12);
                        final String str4 = str3;
                        final ProductIntro.CtaModel ctaModel9 = ctaModel8;
                        str3 = str4;
                        ProductIntro.CtaModel ctaModel10 = ctaModel7;
                        MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-112566895, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ProductIntroScreen$lambda$11;
                                ProductIntroScreen$lambda$11 = ProductIntroScreenKt.ProductIntroScreen$lambda$11(SmithersContext.this, coroutineScope, rememberModalBottomSheetState, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                                return ProductIntroScreen$lambda$11;
                            }
                        }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1951559400, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ProductIntroScreen$lambda$36;
                                ProductIntroScreen$lambda$36 = ProductIntroScreenKt.ProductIntroScreen$lambda$36(toolbarTitle, function0, smithersContext, str, headerTitle, i, sections, coroutineScope, rememberModalBottomSheetState, mutableState, mutableState2, str4, ctaModel9, ctaModel7, z4, m2656rememberPullRefreshStateUuyPYSY, (Composer) obj, ((Integer) obj2).intValue());
                                return ProductIntroScreen$lambda$36;
                            }
                        }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
                        startRestartGroup = startRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z2 = z4;
                        ctaModel6 = ctaModel9;
                        ctaModel5 = ctaModel10;
                    }
                    final String str5 = str3;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ProductIntroScreen$lambda$37;
                                ProductIntroScreen$lambda$37 = ProductIntroScreenKt.ProductIntroScreen$lambda$37(toolbarTitle, function0, str, headerTitle, i, sections, ctaModel5, ctaModel6, str5, z2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                return ProductIntroScreen$lambda$37;
                            }
                        });
                        return;
                    }
                    return;
                }
                i8 = i7;
                if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378, i4 & 1)) {
                }
                final String str52 = str3;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            ctaModel4 = ctaModel2;
            i6 = i3 & 256;
            if (i6 != 0) {
            }
            i7 = i3 & 512;
            if (i7 != 0) {
            }
            i8 = i7;
            if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378, i4 & 1)) {
            }
            final String str522 = str3;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        ctaModel3 = ctaModel;
        i5 = i3 & 128;
        if (i5 == 0) {
        }
        ctaModel4 = ctaModel2;
        i6 = i3 & 256;
        if (i6 != 0) {
        }
        i7 = i3 & 512;
        if (i7 != 0) {
        }
        i8 = i7;
        if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378, i4 & 1)) {
        }
        final String str5222 = str3;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String ProductIntroScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ProductIntroScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductIntroScreen$showFaqSheet(CoroutineScope coroutineScope, MutableState<String> mutableState, MutableState<String> mutableState2, ModalBottomSheetState modalBottomSheetState, String str, String str2) {
        mutableState.setValue(str);
        mutableState2.setValue(str2);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ProductIntroScreenKt$ProductIntroScreen$showFaqSheet$1(modalBottomSheetState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$11(final SmithersContext smithersContext, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@4431L1264,104@4412L1283:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-112566895, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous> (ProductIntroScreen.kt:104)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(952226584, true, new Function3() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductIntroScreen$lambda$11$lambda$10;
                    ProductIntroScreen$lambda$11$lambda$10 = ProductIntroScreenKt.ProductIntroScreen$lambda$11$lambda$10(SmithersContext.this, coroutineScope, modalBottomSheetState, mutableState, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductIntroScreen$lambda$11$lambda$10;
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$11$lambda$10(SmithersContext smithersContext, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, MutableState mutableState, MutableState mutableState2, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C109@4658L6,110@4747L6,105@4449L354,115@4979L10,116@5037L6,112@4820L260,118@5097L228,129@5643L38,123@5342L339:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(952226584, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous> (ProductIntroScreen.kt:105)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("book-open-01"), null, Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 432, 208);
            TextKt.m2626Text4IGK_g(ProductIntroScreen$lambda$1(mutableState), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(ProductIntroScreen$lambda$4(mutableState2), null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, composer, 0, 102);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU(), new MfSParam[0]);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 261751998, "CC(remember):ProductIntroScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductIntroScreen$lambda$11$lambda$10$lambda$9$lambda$8;
                        ProductIntroScreen$lambda$11$lambda$10$lambda$9$lambda$8 = ProductIntroScreenKt.ProductIntroScreen$lambda$11$lambda$10$lambda$9$lambda$8(CoroutineScope.this, modalBottomSheetState);
                        return ProductIntroScreen$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, secondary, null, null, null, false, false, (Function0) rememberedValue, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$11$lambda$10$lambda$9$lambda$8(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ProductIntroScreenKt$ProductIntroScreen$1$1$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36(final String str, final Function0 function0, final SmithersContext smithersContext, final String str2, final String str3, final int i, final List list, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, final MutableState mutableState, final MutableState mutableState2, final String str4, final ProductIntro.CtaModel ctaModel, final ProductIntro.CtaModel ctaModel2, final boolean z, final PullRefreshState pullRefreshState, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C134@5755L677,151@6443L15472,133@5722L16193:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1951559400, i2, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous> (ProductIntroScreen.kt:133)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(1380109065, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductIntroScreen$lambda$36$lambda$16;
                    ProductIntroScreen$lambda$36$lambda$16 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$16(str, function0, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductIntroScreen$lambda$36$lambda$16;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(602052784, true, new Function3() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductIntroScreen$lambda$36$lambda$35;
                    ProductIntroScreen$lambda$36$lambda$35 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$35(str2, str3, i, list, coroutineScope, modalBottomSheetState, mutableState, mutableState2, str4, ctaModel, ctaModel2, z, pullRefreshState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductIntroScreen$lambda$36$lambda$35;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$16(final String str, final Function0 function0, final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@5812L22,139@5969L431,135@5773L645:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380109065, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous> (ProductIntroScreen.kt:135)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1621404786, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductIntroScreen$lambda$36$lambda$16$lambda$12;
                    ProductIntroScreen$lambda$36$lambda$16$lambda$12 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$16$lambda$12(str, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductIntroScreen$lambda$36$lambda$16$lambda$12;
                }
            }, composer, 54), null, null, true, ComposableSingletons$ProductIntroScreenKt.INSTANCE.getLambda$1006312566$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(1980978207, true, new Function3() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductIntroScreen$lambda$36$lambda$16$lambda$15;
                    ProductIntroScreen$lambda$36$lambda$16$lambda$15 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$16$lambda$15(Function0.this, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductIntroScreen$lambda$36$lambda$16$lambda$15;
                }
            }, composer, 54), null, composer, 224262, 70);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$16$lambda$12(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@5814L18:ProductIntroScreen.kt#guwn91");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1621404786, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:136)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$16$lambda$15(Function0 function0, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C:ProductIntroScreen.kt#guwn91");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1980978207, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:140)");
            }
            if (function0 == null) {
                composer.startReplaceGroup(-1823789830);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1823789829);
                ComposerKt.sourceInformation(composer, "*141@6077L275,141@6052L300");
                IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1966751312, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ProductIntroScreen$lambda$36$lambda$16$lambda$15$lambda$14$lambda$13;
                        ProductIntroScreen$lambda$36$lambda$16$lambda$15$lambda$14$lambda$13 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$16$lambda$15$lambda$14$lambda$13(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return ProductIntroScreen$lambda$36$lambda$16$lambda$15$lambda$14$lambda$13;
                    }
                }, composer, 54), composer, 24576, 14);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$16$lambda$15$lambda$14$lambda$13(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@6111L211:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1966751312, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:142)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$35(final String str, final String str2, final int i, final List list, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, final MutableState mutableState, final MutableState mutableState2, final String str3, final ProductIntro.CtaModel ctaModel, final ProductIntro.CtaModel ctaModel2, boolean z, PullRefreshState pullRefreshState, PaddingValues padding, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)152@6468L15437:ProductIntroScreen.kt#guwn91");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(padding) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(602052784, i3, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous> (ProductIntroScreen.kt:152)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1110934829, "C153@6525L14954,407@21497L394:ProductIntroScreen.kt#guwn91");
            Modifier padding2 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, padding2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -905165120, "C162@6857L12543,158@6694L12706,365@19486L6,367@19593L1868,364@19421L2040:ProductIntroScreen.kt#guwn91");
            Modifier testTag = TestTagKt.testTag(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "list");
            ComposerKt.sourceInformationMarkerStart(composer, 2049014099, "CC(remember):ProductIntroScreen.kt#9igjgp");
            boolean changed = composer.changed(str) | composer.changed(str2) | composer.changed(i) | composer.changedInstance(list) | composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25;
                        ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25(list, str, str2, i, coroutineScope, modalBottomSheetState, mutableState, mutableState2, (LazyListScope) obj);
                        return ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(testTag, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            ColoredAreaKt.m11406ColoredArea8V94_ZQ(null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), ColoredAreaBorder.Top, null, ComposableLambdaKt.rememberComposableLambda(-752370812, true, new Function3() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$31;
                    ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$31 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$31(str3, ctaModel, ctaModel2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$31;
                }
            }, composer, 54), composer, 24960, 9);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier padding3 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, padding3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1564177523, "C412@21663L210:ProductIntroScreen.kt#guwn91");
            PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(z, pullRefreshState, boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, composer, PullRefreshState.$stable << 3, 56);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25(final List list, final String str, final String str2, final int i, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1380071743, true, new Function3() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20;
                ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20(str, str2, i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20;
            }
        }), 3, null);
        final ProductIntroScreenKt$ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$$inlined$items$default$1 productIntroScreenKt$ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ProductIntro.Section section) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ProductIntro.Section) obj);
            }
        };
        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i2) {
                return Function1.this.invoke(list.get(i2));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i2, Composer composer, int i3) {
                long m6139getTransparent0d7_KjU;
                long m6139getTransparent0d7_KjU2;
                long m6139getTransparent0d7_KjU3;
                long m6139getTransparent0d7_KjU4;
                Composer composer2 = composer;
                ComposerKt.sourceInformation(composer2, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int i4 = (i3 & 6) == 0 ? i3 | (composer2.changed(lazyItemScope) ? 4 : 2) : i3;
                if ((i3 & 48) == 0) {
                    i4 |= composer2.changed(i2) ? 32 : 16;
                }
                if (!composer2.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i4, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final ProductIntro.Section section = (ProductIntro.Section) list.get(i2);
                composer2.startReplaceGroup(258330778);
                ComposerKt.sourceInformation(composer2, "CN(section):ProductIntroScreen.kt#guwn91");
                if (section instanceof ProductIntro.MarkdownSection) {
                    composer2.startReplaceGroup(258093441);
                    ComposerKt.sourceInformation(composer2, "195@8649L409");
                    MarkdownViewKt.m12080MarkdownViewG_u8Q3M(((ProductIntro.MarkdownSection) section).getMarkdown(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, composer, 0, 100);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else if (section instanceof ProductIntro.Features) {
                    composer2.startReplaceGroup(258658075);
                    ComposerKt.sourceInformation(composer2, "207@9467L10,208@9545L6,204@9192L416,210@9645L794");
                    ProductIntro.Features features = (ProductIntro.Features) section;
                    TextKt.m2626Text4IGK_g(features.getHeader(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
                    composer2 = composer;
                    Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    List<ProductIntro.Features.Item> items = features.getItems();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                    for (ProductIntro.Features.Item item : items) {
                        IIcon icon = item.getIcon();
                        String title = item.getTitle();
                        String description = item.getDescription();
                        ProductIntro.Features.Item.LinkModel link = item.getLink();
                        arrayList.add(new FeatureItem(icon, title, description, link != null ? new LinkSimpleModel(link.getLabel(), false, false, null, null, link.getOnClick(), 30, null) : null));
                    }
                    FeatureListItemKt.FeatureItemsCard(arrayList, m1221padding3ABfNKs, composer2, 0, 0);
                    composer2.endReplaceGroup();
                } else if (section instanceof ProductIntro.SmallCardsSlider) {
                    composer2.startReplaceGroup(260046255);
                    ComposerKt.sourceInformation(composer2, "229@10800L10,230@10878L6,226@10581L360,232@11031L22,232@10995L58,237@11367L746,233@11090L1023,249@12150L10");
                    TextKt.m2626Text4IGK_g(((ProductIntro.SmallCardsSlider) section).getHeader(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
                    ComposerKt.sourceInformationMarkerStart(composer, -1931260074, "CC(remember):ProductIntroScreen.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(section);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = (Function0) new Function0<Integer>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$pagerState$1$1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Integer invoke() {
                                return Integer.valueOf(((ProductIntro.SmallCardsSlider) ProductIntro.Section.this).getCards().size());
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    PagerKt.m1525HorizontalPager8jOkeI(PagerStateKt.rememberPagerState(0, 0.0f, (Function0) rememberedValue, composer, 6, 2), null, PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), null, 0, Dp.m8848constructorimpl(0), null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-458556865, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$2
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(PagerScope pagerScope, Integer num, Composer composer3, Integer num2) {
                            invoke(pagerScope, num.intValue(), composer3, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(PagerScope HorizontalPager, final int i5, Composer composer3, int i6) {
                            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                            ComposerKt.sourceInformation(composer3, "CN(index)243@11810L265,238@11418L657:ProductIntroScreen.kt#guwn91");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-458556865, i6, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:238)");
                            }
                            Modifier maxWidth = LayoutUtilsKt.maxWidth(Modifier.INSTANCE, 0.95f);
                            String title2 = ((ProductIntro.SmallCardsSlider) ProductIntro.Section.this).getCards().get(i5).getTitle();
                            String text = ((ProductIntro.SmallCardsSlider) ProductIntro.Section.this).getCards().get(i5).getText();
                            Integer valueOf = Integer.valueOf(((ProductIntro.SmallCardsSlider) ProductIntro.Section.this).getCards().get(i5).getIllustration());
                            final ProductIntro.Section section2 = ProductIntro.Section.this;
                            InfoSmallCardKt.InfoSmallCard(maxWidth, title2, text, valueOf, null, null, ComposableLambdaKt.rememberComposableLambda(513772823, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$2.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                    invoke(columnScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope InfoSmallCard, Composer composer4, int i7) {
                                    Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
                                    ComposerKt.sourceInformation(composer4, "C:ProductIntroScreen.kt#guwn91");
                                    if (!composer4.shouldExecute((i7 & 17) != 16, i7 & 1)) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(513772823, i7, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:244)");
                                    }
                                    ProductIntro.SmallCardsSlider.Item.LinkModel link2 = ((ProductIntro.SmallCardsSlider) ProductIntro.Section.this).getCards().get(i5).getLink();
                                    if (link2 == null) {
                                        composer4.startReplaceGroup(-1457195884);
                                        composer4.endReplaceGroup();
                                    } else {
                                        composer4.startReplaceGroup(-1457195883);
                                        ComposerKt.sourceInformation(composer4, "*245@11937L50");
                                        LinkSimpleKt.m12065LinkSimple64BRcE(link2.getLabel(), null, 0, null, null, null, null, false, link2.getOnClick(), composer4, 0, 254);
                                        composer4.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 1572864, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24576, 16346);
                    composer2 = composer;
                    SpacersKt.Spacer16(composer2, 0);
                    composer2.endReplaceGroup();
                } else if (section instanceof ProductIntro.ActionCard) {
                    composer2.startReplaceGroup(261732841);
                    ComposerKt.sourceInformation(composer2, "256@12576L825,253@12296L1105");
                    if (((ProductIntro.ActionCard) section).getHighlightedBackground()) {
                        composer2.startReplaceGroup(-1931215193);
                        ComposerKt.sourceInformation(composer2, "254@12412L6");
                        m6139getTransparent0d7_KjU4 = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getSpace().getTertiary().m12646getRegular0d7_KjU();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1931214581);
                        composer2.endReplaceGroup();
                        m6139getTransparent0d7_KjU4 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                    }
                    ColoredAreaKt.m11406ColoredArea8V94_ZQ(null, m6139getTransparent0d7_KjU4, ColoredAreaBorder.None, null, ComposableLambdaKt.rememberComposableLambda(-658450127, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope ColoredArea, Composer composer3, int i5) {
                            Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
                            ComposerKt.sourceInformation(composer3, "C257@12618L745:ProductIntroScreen.kt#guwn91");
                            if (!composer3.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-658450127, i5, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:257)");
                            }
                            ActionCardKt.ActionCard(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), ((ProductIntro.ActionCard) ProductIntro.Section.this).getInteraction(), ((ProductIntro.ActionCard) ProductIntro.Section.this).getImage(), ((ProductIntro.ActionCard) ProductIntro.Section.this).getTitle(), ((ProductIntro.ActionCard) ProductIntro.Section.this).getBody(), ((ProductIntro.ActionCard) ProductIntro.Section.this).getTags(), ((ProductIntro.ActionCard) ProductIntro.Section.this).getListItems(), ((ProductIntro.ActionCard) ProductIntro.Section.this).getCaption(), null, composer3, 0, 256);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 24960, 9);
                    composer2.endReplaceGroup();
                } else if (section instanceof ProductIntro.MediumCard) {
                    composer2.startReplaceGroup(262995998);
                    ComposerKt.sourceInformation(composer2, "276@13817L1860,273@13537L2140");
                    if (((ProductIntro.MediumCard) section).getHighlightedBackground()) {
                        composer2.startReplaceGroup(-1931175481);
                        ComposerKt.sourceInformation(composer2, "274@13653L6");
                        m6139getTransparent0d7_KjU3 = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getSpace().getTertiary().m12646getRegular0d7_KjU();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1931174869);
                        composer2.endReplaceGroup();
                        m6139getTransparent0d7_KjU3 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                    }
                    ColoredAreaKt.m11406ColoredArea8V94_ZQ(null, m6139getTransparent0d7_KjU3, ColoredAreaBorder.None, null, ComposableLambdaKt.rememberComposableLambda(-204029518, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope ColoredArea, Composer composer3, int i5) {
                            Composer composer4 = composer3;
                            Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
                            ComposerKt.sourceInformation(composer4, "C290@14826L771,285@14452L1187:ProductIntroScreen.kt#guwn91");
                            if (!composer4.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-204029518, i5, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:277)");
                            }
                            String header = ((ProductIntro.MediumCard) ProductIntro.Section.this).getHeader();
                            if (header == null) {
                                composer4.startReplaceGroup(-864572745);
                            } else {
                                composer4.startReplaceGroup(-864572744);
                                ComposerKt.sourceInformation(composer4, "*281@14212L10,282@14298L6,278@13925L444");
                                TextKt.m2626Text4IGK_g(header, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(composer4, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer4, MoneyfarmTheme.$stable).getH5(), composer3, 0, 0, 65528);
                                composer4 = composer3;
                            }
                            composer4.endReplaceGroup();
                            String title2 = ((ProductIntro.MediumCard) ProductIntro.Section.this).getTitle();
                            String description2 = ((ProductIntro.MediumCard) ProductIntro.Section.this).getDescription();
                            List<BulletPointItem> bulletPoints = ((ProductIntro.MediumCard) ProductIntro.Section.this).getBulletPoints();
                            Integer illustration = ((ProductIntro.MediumCard) ProductIntro.Section.this).getIllustration();
                            final ProductIntro.Section section2 = ProductIntro.Section.this;
                            InfoMediumCardKt.InfoMediumCard(null, title2, description2, bulletPoints, illustration, ComposableLambdaKt.rememberComposableLambda(106763383, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$4.2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                    invoke(composer5, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i6) {
                                    ComposerKt.sourceInformation(composer5, "C:ProductIntroScreen.kt#guwn91");
                                    if (!composer5.shouldExecute((i6 & 3) != 2, i6 & 1)) {
                                        composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(106763383, i6, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:291)");
                                    }
                                    if (((ProductIntro.MediumCard) ProductIntro.Section.this).getCta() == null) {
                                        composer5.startReplaceGroup(-1997531765);
                                    } else {
                                        composer5.startReplaceGroup(-1982728831);
                                        ComposerKt.sourceInformation(composer5, "297@15361L140,292@14955L546");
                                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        String label = ((ProductIntro.MediumCard) ProductIntro.Section.this).getCta().getLabel();
                                        ButtonSimpleStyle style = ((ProductIntro.MediumCard) ProductIntro.Section.this).getCta().getStyle();
                                        ButtonSimpleSize size = ((ProductIntro.MediumCard) ProductIntro.Section.this).getCta().getSize();
                                        ComposerKt.sourceInformationMarkerStart(composer5, -479586781, "CC(remember):ProductIntroScreen.kt#9igjgp");
                                        boolean changedInstance2 = composer5.changedInstance(ProductIntro.Section.this);
                                        final ProductIntro.Section section3 = ProductIntro.Section.this;
                                        Object rememberedValue2 = composer5.rememberedValue();
                                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$4$2$1$1
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() {
                                                    ((ProductIntro.MediumCard) ProductIntro.Section.this).getCta().getOnClick().invoke();
                                                }
                                            };
                                            composer5.updateRememberedValue(rememberedValue2);
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(label, fillMaxWidth$default, style, size, null, null, false, false, (Function0) rememberedValue2, composer5, 48, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
                                    }
                                    composer5.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 24960, 9);
                    composer2.endReplaceGroup();
                } else if (section instanceof ProductIntro.Header) {
                    composer2.startReplaceGroup(265208127);
                    ComposerKt.sourceInformation(composer2, "310@16089L515,307@15809L795");
                    if (((ProductIntro.Header) section).getHighlightedBackground()) {
                        composer2.startReplaceGroup(-1931102777);
                        ComposerKt.sourceInformation(composer2, "308@15925L6");
                        m6139getTransparent0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getSpace().getTertiary().m12646getRegular0d7_KjU();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1931102165);
                        composer2.endReplaceGroup();
                        m6139getTransparent0d7_KjU2 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                    }
                    ColoredAreaKt.m11406ColoredArea8V94_ZQ(null, m6139getTransparent0d7_KjU2, ColoredAreaBorder.None, null, ComposableLambdaKt.rememberComposableLambda(250391091, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope ColoredArea, Composer composer3, int i5) {
                            Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
                            ComposerKt.sourceInformation(composer3, "C314@16417L10,315@16499L6,311@16131L435:ProductIntroScreen.kt#guwn91");
                            if (!composer3.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(250391091, i5, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:311)");
                            }
                            TextKt.m2626Text4IGK_g(((ProductIntro.Header) ProductIntro.Section.this).getText(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getH5(), composer3, 0, 0, 65528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 24960, 9);
                    composer2.endReplaceGroup();
                } else if (section instanceof ProductIntro.Faqs) {
                    composer2.startReplaceGroup(266177683);
                    ComposerKt.sourceInformation(composer2, "324@17014L2191,321@16734L2471");
                    if (((ProductIntro.Faqs) section).getHighlightedBackground()) {
                        composer2.startReplaceGroup(-1931073177);
                        ComposerKt.sourceInformation(composer2, "322@16850L6");
                        m6139getTransparent0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getSpace().getTertiary().m12646getRegular0d7_KjU();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1931072565);
                        composer2.endReplaceGroup();
                        m6139getTransparent0d7_KjU = Color.INSTANCE.m6139getTransparent0d7_KjU();
                    }
                    long j = m6139getTransparent0d7_KjU;
                    ColoredAreaBorder coloredAreaBorder = ColoredAreaBorder.None;
                    final CoroutineScope coroutineScope2 = coroutineScope;
                    final ModalBottomSheetState modalBottomSheetState2 = modalBottomSheetState;
                    final MutableState mutableState3 = mutableState;
                    final MutableState mutableState4 = mutableState2;
                    ColoredAreaKt.m11406ColoredArea8V94_ZQ(null, j, coloredAreaBorder, null, ComposableLambdaKt.rememberComposableLambda(704811700, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v1 */
                        /* JADX WARN: Type inference failed for: r0v2, types: [int, boolean] */
                        /* JADX WARN: Type inference failed for: r0v5 */
                        public final void invoke(ColumnScope ColoredArea, Composer composer3, int i5) {
                            ?? r0;
                            Composer composer4 = composer3;
                            Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
                            ComposerKt.sourceInformation(composer4, "C338@17979L1137,333@17649L1467,356@19157L10:ProductIntroScreen.kt#guwn91");
                            if (!composer4.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(704811700, i5, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:325)");
                            }
                            String header = ((ProductIntro.Faqs) ProductIntro.Section.this).getHeader();
                            if (header == null) {
                                composer4.startReplaceGroup(-1049681291);
                                composer4.endReplaceGroup();
                                r0 = 1;
                            } else {
                                composer4.startReplaceGroup(-1049681290);
                                ComposerKt.sourceInformation(composer4, "*329@17409L10,330@17495L6,326@17122L444");
                                r0 = 1;
                                TextKt.m2626Text4IGK_g(header, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(composer4, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer4, MoneyfarmTheme.$stable).getH5(), composer3, 0, 0, 65528);
                                composer4 = composer3;
                                composer4.endReplaceGroup();
                            }
                            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, r0, null);
                            CardBorder.Default r2 = CardBorder.Default.INSTANCE;
                            final ProductIntro.Section section2 = ProductIntro.Section.this;
                            final CoroutineScope coroutineScope3 = coroutineScope2;
                            final ModalBottomSheetState modalBottomSheetState3 = modalBottomSheetState2;
                            final MutableState<String> mutableState5 = mutableState3;
                            final MutableState<String> mutableState6 = mutableState4;
                            CardSimpleKt.CardSimple(fillMaxWidth$default, r2, null, ComposableLambdaKt.rememberComposableLambda(2005623462, r0, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$6.2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                    invoke(composer5, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i6) {
                                    final ModalBottomSheetState modalBottomSheetState4;
                                    final MutableState<String> mutableState7;
                                    final MutableState<String> mutableState8;
                                    Composer composer6 = composer5;
                                    ComposerKt.sourceInformation(composer6, "C339@18025L1049:ProductIntroScreen.kt#guwn91");
                                    if (!composer6.shouldExecute((i6 & 3) != 2, i6 & 1)) {
                                        composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2005623462, i6, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:339)");
                                    }
                                    ProductIntro.Section section3 = ProductIntro.Section.this;
                                    final CoroutineScope coroutineScope4 = coroutineScope3;
                                    ModalBottomSheetState modalBottomSheetState5 = modalBottomSheetState3;
                                    MutableState<String> mutableState9 = mutableState5;
                                    MutableState<String> mutableState10 = mutableState6;
                                    ComposerKt.sourceInformationMarkerStart(composer6, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer6, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
                                    CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer6, companion);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer6.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer6.startReusableNode();
                                    if (composer6.getInserting()) {
                                        composer6.createNode(constructor);
                                    } else {
                                        composer6.useNode();
                                    }
                                    Composer m5397constructorimpl = Updater.m5397constructorimpl(composer6);
                                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1562890571, "C:ProductIntroScreen.kt#guwn91");
                                    composer6.startReplaceGroup(-1158793986);
                                    ComposerKt.sourceInformation(composer6, "*345@18519L405,341@18183L795");
                                    int i7 = 0;
                                    for (Object obj : ((ProductIntro.Faqs) section3).getEntries()) {
                                        int i8 = i7 + 1;
                                        if (i7 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        final ProductIntro.Faqs.Entry entry = (ProductIntro.Faqs.Entry) obj;
                                        int i9 = i7;
                                        String title2 = entry.getTitle();
                                        boolean z = i9 == 0;
                                        HugeIcons icon2 = entry.getIcon();
                                        if (icon2 == null) {
                                            icon2 = HugeIcons.INSTANCE.getIcon("help-circle");
                                        }
                                        ComposerKt.sourceInformationMarkerStart(composer6, 2099363270, "CC(remember):ProductIntroScreen.kt#9igjgp");
                                        boolean changedInstance2 = composer6.changedInstance(entry) | composer6.changedInstance(coroutineScope4) | composer6.changedInstance(modalBottomSheetState5);
                                        Object rememberedValue2 = composer6.rememberedValue();
                                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            modalBottomSheetState4 = modalBottomSheetState5;
                                            mutableState7 = mutableState9;
                                            mutableState8 = mutableState10;
                                            rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$ProductIntroScreen$2$2$1$1$1$1$2$6$2$1$1$1$1
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() {
                                                    Function0<Unit> onClick = ProductIntro.Faqs.Entry.this.getOnClick();
                                                    if (onClick != null) {
                                                        onClick.invoke();
                                                    } else {
                                                        ProductIntro.Faqs.Entry entry2 = ProductIntro.Faqs.Entry.this;
                                                        ProductIntroScreenKt.ProductIntroScreen$showFaqSheet(coroutineScope4, mutableState7, mutableState8, modalBottomSheetState4, entry2.getTitle(), entry2.getMarkdown());
                                                    }
                                                    Function0<Unit> onTrack = ProductIntro.Faqs.Entry.this.getOnTrack();
                                                    if (onTrack != null) {
                                                        onTrack.invoke();
                                                    }
                                                }
                                            };
                                            composer6.updateRememberedValue(rememberedValue2);
                                        } else {
                                            modalBottomSheetState4 = modalBottomSheetState5;
                                            mutableState7 = mutableState9;
                                            mutableState8 = mutableState10;
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer6);
                                        FAQListKt.FAQListItem(title2, z, (Function0) rememberedValue2, null, icon2, null, composer6, 0, 40);
                                        composer6 = composer5;
                                        mutableState9 = mutableState7;
                                        mutableState10 = mutableState8;
                                        modalBottomSheetState5 = modalBottomSheetState4;
                                        i7 = i8;
                                    }
                                    composer5.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, 3120, 4);
                            SpacersKt.Spacer16(composer4, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 24960, 9);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1930996055);
                    composer2.endReplaceGroup();
                    throw new NotImplementedError("An operation is not implemented: Implement remaining section types");
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20(final String str, final String str2, final int i, LazyItemScope item, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C165@6991L6,167@7117L1263,164@6918L1462,190@8409L10:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380071743, i2, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:164)");
            }
            ColoredAreaKt.m11406ColoredArea8V94_ZQ(null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), ColoredAreaBorder.Bottom, null, ComposableLambdaKt.rememberComposableLambda(-824132977, true, new Function3() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20$lambda$19;
                    ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20$lambda$19 = ProductIntroScreenKt.ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20$lambda$19(str, str2, i, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20$lambda$19;
                }
            }, composer, 54), composer, 24960, 9);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$26$lambda$25$lambda$20$lambda$19(String str, String str2, int i, ColumnScope ColoredArea, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
        ComposerKt.sourceInformation(composer, "C171@7321L1029:ProductIntroScreen.kt#guwn91");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-824132977, i2, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:168)");
            }
            if (str == null) {
                composer.startReplaceGroup(-1712403402);
            } else {
                composer.startReplaceGroup(-1712403401);
                ComposerKt.sourceInformation(composer, "*169@7206L48");
                InfoBarKt.InfoBar(str, null, InfoBarStyle.Default.INSTANCE, null, composer, InfoBarStyle.Default.$stable << 6, 10);
            }
            composer.endReplaceGroup();
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1998973503, "C180@7862L10,181@7940L6,177@7661L342,185@8171L40,183@8040L276:ProductIntroScreen.kt#guwn91");
            TextKt.m2626Text4IGK_g(str2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH3(), composer, 0, 0, 65528);
            ImageKt.Image(PainterResources_androidKt.painterResource(i, composer, 0), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(MenuKt.InTransitionDuration)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen$lambda$36$lambda$35$lambda$34$lambda$32$lambda$31(String str, ProductIntro.CtaModel ctaModel, ProductIntro.CtaModel ctaModel2, ColumnScope ColoredArea, Composer composer, int i) {
        RowScopeInstance rowScopeInstance;
        int i2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
        ComposerKt.sourceInformation(composer2, "C368@19619L10,369@19654L1133,403@21429L10:ProductIntroScreen.kt#guwn91");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-752370812, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroScreen.kt:368)");
            }
            SpacersKt.Spacer16(composer2, 0);
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1223paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -868228691, "C:ProductIntroScreen.kt#guwn91");
            if (ctaModel == null) {
                composer2.startReplaceGroup(-868228507);
                composer2.endReplaceGroup();
                rowScopeInstance = rowScopeInstance2;
            } else {
                composer2.startReplaceGroup(-868228506);
                ComposerKt.sourceInformation(composer2, "*375@19935L325,381@20293L10");
                rowScopeInstance = rowScopeInstance2;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaModel.getLabel(), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, ctaModel.getOnClick(), composer2, ButtonSimpleStyle.Secondary.$stable << 6, 248);
                SpacersKt.Spacer16(composer2, 0);
                composer2.endReplaceGroup();
            }
            if (ctaModel2 == null) {
                composer2.startReplaceGroup(-867756842);
            } else {
                composer2.startReplaceGroup(-867756841);
                ComposerKt.sourceInformation(composer2, "*384@20412L319");
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaModel2.getLabel(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, ctaModel2.getOnClick(), composer2, ButtonSimpleStyle.Primary.$stable << 6, 248);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (str == null) {
                composer2.startReplaceGroup(1556693782);
                composer2.endReplaceGroup();
                i2 = 0;
            } else {
                composer2.startReplaceGroup(1556693783);
                ComposerKt.sourceInformation(composer2, "*399@21246L10,400@21321L6,393@20855L523");
                TextKt.m2626Text4IGK_g(str, SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65016);
                composer2 = composer;
                composer2.endReplaceGroup();
                i2 = 0;
            }
            SpacersKt.Spacer16(composer2, i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
