package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiniCardAction.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001aa\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00012\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017¨\u0006!"}, d2 = {"MiniCardAction", "", "modifier", "Landroidx/compose/ui/Modifier;", "label", "", "illustration", "", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "fillRemainingHeight", "", "cta", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "onCardClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILjava/util/List;ZLcom/moneyfarm/ds/composables/models/ButtonSimpleModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "MiniCardActionLongLabelContent", "(Landroidx/compose/runtime/Composer;I)V", "MiniCardActionLongLabelPreview", "MiniCardActionShortLabelContent", "MiniCardActionShortLabelPreview", "MiniCardActionNoCtaContent", "MiniCardActionNoCtaPreview", "MiniCardActionNoTagContent", "MiniCardActionNoTagPreview", "MiniCardActionNoTagNoCtaContent", "MiniCardActionNoTagNoCtaPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MiniCardActionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardAction$lambda$9(Modifier modifier, String str, int i, List list, boolean z, ButtonSimpleModel buttonSimpleModel, Function0 function0, int i2, int i3, Composer composer, int i4) {
        MiniCardAction(modifier, str, i, list, z, buttonSimpleModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionLongLabelContent$lambda$16(int i, Composer composer, int i2) {
        MiniCardActionLongLabelContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionLongLabelPreview$lambda$17(int i, Composer composer, int i2) {
        MiniCardActionLongLabelPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionNoCtaContent$lambda$22(int i, Composer composer, int i2) {
        MiniCardActionNoCtaContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionNoCtaPreview$lambda$23(int i, Composer composer, int i2) {
        MiniCardActionNoCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionNoTagContent$lambda$26(int i, Composer composer, int i2) {
        MiniCardActionNoTagContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionNoTagNoCtaContent$lambda$28(int i, Composer composer, int i2) {
        MiniCardActionNoTagNoCtaContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionNoTagNoCtaPreview$lambda$29(int i, Composer composer, int i2) {
        MiniCardActionNoTagNoCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionNoTagPreview$lambda$27(int i, Composer composer, int i2) {
        MiniCardActionNoTagPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionShortLabelContent$lambda$20(int i, Composer composer, int i2) {
        MiniCardActionShortLabelContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardActionShortLabelPreview$lambda$21(int i, Composer composer, int i2) {
        MiniCardActionShortLabelPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MiniCardAction(Modifier modifier, final String label, final int i, List<Tag> list, boolean z, ButtonSimpleModel buttonSimpleModel, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        List<Tag> list2;
        int i5;
        boolean z2;
        int i6;
        ButtonSimpleModel buttonSimpleModel2;
        int i7;
        Function0<Unit> function02;
        final Modifier modifier2;
        final List<Tag> list3;
        final boolean z3;
        final ButtonSimpleModel buttonSimpleModel3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(label, "label");
        Composer startRestartGroup = composer.startRestartGroup(-1739015862);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardAction)N(modifier,label,illustration,tags,fillRemainingHeight,cta,onCardClick)50@1968L6,51@2022L6,53@2117L12,54@2170L6,46@1836L2150:MiniCardAction.kt#o4hur0");
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(label) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        int i9 = i3 & 8;
        if (i9 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            list2 = list;
            i4 |= startRestartGroup.changedInstance(list2) ? 2048 : 1024;
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                z2 = z;
                i4 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((196608 & i2) == 0) {
                    buttonSimpleModel2 = buttonSimpleModel;
                    i4 |= startRestartGroup.changed(buttonSimpleModel2) ? 131072 : 65536;
                    i7 = i3 & 64;
                    if (i7 == 0) {
                        i4 |= 1572864;
                    } else if ((1572864 & i2) == 0) {
                        function02 = function0;
                        i4 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
                        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                            startRestartGroup.skipToGroupEnd();
                            modifier2 = modifier;
                            list3 = list2;
                            z3 = z2;
                            buttonSimpleModel3 = buttonSimpleModel2;
                            function03 = function02;
                        } else {
                            Modifier.Companion companion = i8 != 0 ? Modifier.INSTANCE : modifier;
                            final List<Tag> emptyList = i9 != 0 ? CollectionsKt.emptyList() : list2;
                            if (i5 != 0) {
                                z2 = true;
                            }
                            ButtonSimpleModel buttonSimpleModel4 = i6 != 0 ? null : buttonSimpleModel2;
                            Function0<Unit> function04 = i7 != 0 ? null : function02;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1739015862, i4, -1, "com.moneyfarm.ds.composables.MiniCardAction (MiniCardAction.kt:45)");
                            }
                            Modifier border = BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1278width3ABfNKs(SizeKt.m1261heightInVpY3zN4$default(companion, 0.0f, Dp.m8848constructorimpl(200), 1, null), Dp.m8848constructorimpl(140)), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU(), null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium());
                            if (function04 != null) {
                                border = ClickableKt.m687clickableoSLSa3U$default(border, false, null, null, null, function04, 15, null);
                            }
                            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(border, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1634780732, "C69@2571L64,67@2497L187,75@2694L9,76@2712L114,98@3370L10,99@3424L6,96@3303L254:MiniCardAction.kt#o4hur0");
                            int i10 = i4;
                            boolean z4 = z2;
                            Modifier modifier3 = companion;
                            ImageKt.Image(PainterResources_androidKt.painterResource(i, startRestartGroup, (i4 >> 6) & 14), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(60)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 432, MenuKt.InTransitionDuration);
                            SpacersKt.Spacer8(startRestartGroup, 0);
                            SpacerKt.Spacer(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, z4), startRestartGroup, 0);
                            if ((!emptyList.isEmpty() ? emptyList : null) == null) {
                                startRestartGroup.startReplaceGroup(-1634444539);
                            } else {
                                startRestartGroup.startReplaceGroup(-1634444538);
                                ComposerKt.sourceInformation(startRestartGroup, "*85@3071L189,82@2887L373,93@3274L9");
                                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1496763510, true, new Function3() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        Unit MiniCardAction$lambda$8$lambda$5$lambda$4;
                                        MiniCardAction$lambda$8$lambda$5$lambda$4 = MiniCardActionKt.MiniCardAction$lambda$8$lambda$5$lambda$4(emptyList, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        return MiniCardAction$lambda$8$lambda$5$lambda$4;
                                    }
                                }, startRestartGroup, 54), startRestartGroup, 1573296, 57);
                                SpacersKt.Spacer2(startRestartGroup, 0);
                            }
                            startRestartGroup.endReplaceGroup();
                            int i11 = (i10 >> 3) & 14;
                            List<Tag> list4 = emptyList;
                            TextKt.m2626Text4IGK_g(label, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, 2, 2, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2(), startRestartGroup, i11, 27696, 38906);
                            startRestartGroup = startRestartGroup;
                            if (buttonSimpleModel4 == null) {
                                startRestartGroup.startReplaceGroup(-1633747659);
                            } else {
                                startRestartGroup.startReplaceGroup(-1633747658);
                                ComposerKt.sourceInformation(startRestartGroup, "*110@3721L9,112@3744L226");
                                if (!Intrinsics.areEqual(buttonSimpleModel4.getSize(), ButtonSimpleSize.Small.INSTANCE)) {
                                    throw new IllegalArgumentException("CTA size must be the 'Small' one".toString());
                                }
                                SpacersKt.Spacer8(startRestartGroup, 0);
                                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(buttonSimpleModel4.getLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), buttonSimpleModel4.getStyle(), buttonSimpleModel4.getSize(), null, null, false, false, buttonSimpleModel4.getOnClick(), startRestartGroup, 48, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
                                startRestartGroup = startRestartGroup;
                            }
                            startRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            buttonSimpleModel3 = buttonSimpleModel4;
                            list3 = list4;
                            modifier2 = modifier3;
                            z3 = z4;
                            function03 = function04;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MiniCardAction$lambda$9;
                                    MiniCardAction$lambda$9 = MiniCardActionKt.MiniCardAction$lambda$9(Modifier.this, label, i, list3, z3, buttonSimpleModel3, function03, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return MiniCardAction$lambda$9;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function02 = function0;
                    if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                buttonSimpleModel2 = buttonSimpleModel;
                i7 = i3 & 64;
                if (i7 == 0) {
                }
                function02 = function0;
                if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            z2 = z;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            buttonSimpleModel2 = buttonSimpleModel;
            i7 = i3 & 64;
            if (i7 == 0) {
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        list2 = list;
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        z2 = z;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        buttonSimpleModel2 = buttonSimpleModel;
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardAction$lambda$8$lambda$5$lambda$4(List list, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*87@3165L63,87@3137L91:MiniCardAction.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1496763510, i, -1, "com.moneyfarm.ds.composables.MiniCardAction.<anonymous>.<anonymous>.<anonymous> (MiniCardAction.kt:86)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final Tag tag = (Tag) it.next();
                MfTag.INSTANCE.WithText(tag.getStyle(), null, null, ComposableLambdaKt.rememberComposableLambda(1826887856, true, new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit MiniCardAction$lambda$8$lambda$5$lambda$4$lambda$3$lambda$2;
                        MiniCardAction$lambda$8$lambda$5$lambda$4$lambda$3$lambda$2 = MiniCardActionKt.MiniCardAction$lambda$8$lambda$5$lambda$4$lambda$3$lambda$2(Tag.this, (Composer) obj, ((Integer) obj2).intValue());
                        return MiniCardAction$lambda$8$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                }, composer, 54), composer, 27648, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniCardAction$lambda$8$lambda$5$lambda$4$lambda$3$lambda$2(Tag tag, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@3191L15:MiniCardAction.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1826887856, i, -1, "com.moneyfarm.ds.composables.MiniCardAction.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MiniCardAction.kt:88)");
            }
            TextKt.m2626Text4IGK_g(tag.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1763000788);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)125@4076L140,125@4061L155:MiniCardAction.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1763000788, i2, -1, "com.moneyfarm.ds.composables.Preview (MiniCardAction.kt:124)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1431557720, true, new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$12;
                    Preview$lambda$12 = MiniCardActionKt.Preview$lambda$12(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = MiniCardActionKt.Preview$lambda$13(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$12(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C126@4094L116,126@4086L124:MiniCardAction.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1431557720, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (MiniCardAction.kt:126)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(167643116, true, new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$12$lambda$11;
                    Preview$lambda$12$lambda$11 = MiniCardActionKt.Preview$lambda$12$lambda$11(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$12$lambda$11(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@4108L92:MiniCardAction.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(167643116, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (MiniCardAction.kt:127)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1000293976, "C128@4177L9:MiniCardAction.kt#o4hur0");
            function2.invoke(composer, 0);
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

    public static final void MiniCardActionLongLabelContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1867197011);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionLongLabelContent)147@4684L2,137@4294L398:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1867197011, i, -1, "com.moneyfarm.ds.composables.MiniCardActionLongLabelContent (MiniCardAction.kt:136)");
            }
            int i2 = R.drawable.debug_ic_avatar_placeholder;
            List listOf = CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag", null, 4, null));
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ButtonSimpleSize.Small small = ButtonSimpleSize.Small.INSTANCE;
            ButtonSimpleStyle.Primary primary2 = primary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 920017007, "CC(remember):MiniCardAction.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MiniCardAction(null, "Very very very very very long label", i2, listOf, false, new ButtonSimpleModel("CTA label", false, false, null, small, primary2, (Function0) rememberedValue, 14, null), null, startRestartGroup, 48, 81);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionLongLabelContent$lambda$16;
                    MiniCardActionLongLabelContent$lambda$16 = MiniCardActionKt.MiniCardActionLongLabelContent$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionLongLabelContent$lambda$16;
                }
            });
        }
    }

    public static final void MiniCardActionLongLabelPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1643648188);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionLongLabelPreview)154@4789L56:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1643648188, i, -1, "com.moneyfarm.ds.composables.MiniCardActionLongLabelPreview (MiniCardAction.kt:153)");
            }
            Preview(ComposableSingletons$MiniCardActionKt.INSTANCE.m11722getLambda$2007530561$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionLongLabelPreview$lambda$17;
                    MiniCardActionLongLabelPreview$lambda$17 = MiniCardActionKt.MiniCardActionLongLabelPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionLongLabelPreview$lambda$17;
                }
            });
        }
    }

    public static final void MiniCardActionShortLabelContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1311047863);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionShortLabelContent)172@5290L2,162@4924L374:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1311047863, i, -1, "com.moneyfarm.ds.composables.MiniCardActionShortLabelContent (MiniCardAction.kt:161)");
            }
            int i2 = R.drawable.debug_ic_avatar_placeholder;
            List listOf = CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag", null, 4, null));
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ButtonSimpleSize.Small small = ButtonSimpleSize.Small.INSTANCE;
            ButtonSimpleStyle.Primary primary2 = primary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1491592729, "CC(remember):MiniCardAction.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MiniCardAction(null, "Short label", i2, listOf, false, new ButtonSimpleModel("CTA label", false, false, null, small, primary2, (Function0) rememberedValue, 14, null), null, startRestartGroup, 48, 81);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionShortLabelContent$lambda$20;
                    MiniCardActionShortLabelContent$lambda$20 = MiniCardActionKt.MiniCardActionShortLabelContent$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionShortLabelContent$lambda$20;
                }
            });
        }
    }

    public static final void MiniCardActionShortLabelPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(526925766);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionShortLabelPreview)179@5396L57:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(526925766, i, -1, "com.moneyfarm.ds.composables.MiniCardActionShortLabelPreview (MiniCardAction.kt:178)");
            }
            Preview(ComposableSingletons$MiniCardActionKt.INSTANCE.m11723getLambda$990465757$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionShortLabelPreview$lambda$21;
                    MiniCardActionShortLabelPreview$lambda$21 = MiniCardActionKt.MiniCardActionShortLabelPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionShortLabelPreview$lambda$21;
                }
            });
        }
    }

    public static final void MiniCardActionNoCtaContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2090413354);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionNoCtaContent)187@5527L223:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2090413354, i, -1, "com.moneyfarm.ds.composables.MiniCardActionNoCtaContent (MiniCardAction.kt:186)");
            }
            MiniCardAction(null, "Mini card action no CTA label", R.drawable.debug_ic_avatar_placeholder, CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag", null, 4, null)), false, null, null, startRestartGroup, 48, 113);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionNoCtaContent$lambda$22;
                    MiniCardActionNoCtaContent$lambda$22 = MiniCardActionKt.MiniCardActionNoCtaContent$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionNoCtaContent$lambda$22;
                }
            });
        }
    }

    public static final void MiniCardActionNoCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1420431845);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionNoCtaPreview)199@5843L52:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1420431845, i, -1, "com.moneyfarm.ds.composables.MiniCardActionNoCtaPreview (MiniCardAction.kt:198)");
            }
            Preview(ComposableSingletons$MiniCardActionKt.INSTANCE.getLambda$281508456$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionNoCtaPreview$lambda$23;
                    MiniCardActionNoCtaPreview$lambda$23 = MiniCardActionKt.MiniCardActionNoCtaPreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionNoCtaPreview$lambda$23;
                }
            });
        }
    }

    public static final void MiniCardActionNoTagContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1553937524);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionNoTagContent)214@6263L2,207@5969L302:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1553937524, i, -1, "com.moneyfarm.ds.composables.MiniCardActionNoTagContent (MiniCardAction.kt:206)");
            }
            int i2 = R.drawable.debug_ic_avatar_placeholder;
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ButtonSimpleSize.Small small = ButtonSimpleSize.Small.INSTANCE;
            ButtonSimpleStyle.Primary primary2 = primary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1314670094, "CC(remember):MiniCardAction.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MiniCardAction(null, "Mini card action no tags label", i2, null, false, new ButtonSimpleModel("CTA label", false, false, null, small, primary2, (Function0) rememberedValue, 14, null), null, startRestartGroup, 48, 89);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionNoTagContent$lambda$26;
                    MiniCardActionNoTagContent$lambda$26 = MiniCardActionKt.MiniCardActionNoTagContent$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionNoTagContent$lambda$26;
                }
            });
        }
    }

    public static final void MiniCardActionNoTagPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1956907675);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionNoTagPreview)221@6364L52:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1956907675, i, -1, "com.moneyfarm.ds.composables.MiniCardActionNoTagPreview (MiniCardAction.kt:220)");
            }
            Preview(ComposableSingletons$MiniCardActionKt.INSTANCE.getLambda$817984286$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionNoTagPreview$lambda$27;
                    MiniCardActionNoTagPreview$lambda$27 = MiniCardActionKt.MiniCardActionNoTagPreview$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionNoTagPreview$lambda$27;
                }
            });
        }
    }

    public static final void MiniCardActionNoTagNoCtaContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-291483303);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionNoTagNoCtaContent)229@6495L140:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-291483303, i, -1, "com.moneyfarm.ds.composables.MiniCardActionNoTagNoCtaContent (MiniCardAction.kt:228)");
            }
            MiniCardAction(null, "Mini card action no tags no CTA label", R.drawable.debug_ic_avatar_placeholder, null, false, null, null, startRestartGroup, 48, 121);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionNoTagNoCtaContent$lambda$28;
                    MiniCardActionNoTagNoCtaContent$lambda$28 = MiniCardActionKt.MiniCardActionNoTagNoCtaContent$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionNoTagNoCtaContent$lambda$28;
                }
            });
        }
    }

    public static final void MiniCardActionNoTagNoCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1075605400);
        ComposerKt.sourceInformation(startRestartGroup, "C(MiniCardActionNoTagNoCtaPreview)238@6733L57:MiniCardAction.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1075605400, i, -1, "com.moneyfarm.ds.composables.MiniCardActionNoTagNoCtaPreview (MiniCardAction.kt:237)");
            }
            Preview(ComposableSingletons$MiniCardActionKt.INSTANCE.getLambda$1701970373$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MiniCardActionKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MiniCardActionNoTagNoCtaPreview$lambda$29;
                    MiniCardActionNoTagNoCtaPreview$lambda$29 = MiniCardActionKt.MiniCardActionNoTagNoCtaPreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MiniCardActionNoTagNoCtaPreview$lambda$29;
                }
            });
        }
    }
}
