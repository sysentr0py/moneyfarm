package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.MessageData;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Message.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\r\u0010\f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r¨\u0006\u0018"}, d2 = {"Message", "", "data", "Lcom/moneyfarm/ds/composables/MessageData;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/ds/composables/MessageData;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "(Lcom/moneyfarm/ds/composables/MessageData;Landroidx/compose/runtime/Composer;I)V", "messageFullData", "style", "Lcom/moneyfarm/ds/composables/MessageData$Style;", "MessageFullDefaultPreview", "(Landroidx/compose/runtime/Composer;I)V", "MessageFullReadPreview", "messageNoIconData", "MessageNoIconDefaultPreview", "MessageNoIconReadPreview", "messageNoTextData", "MessageNoTextDefaultPreview", "MessageNoTextReadPreview", "messageNoIconNoTextData", "MessageNoIconNoTextDefaultPreview", "MessageNoIconNoTextReadPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MessageKt {

    /* compiled from: Message.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageData.Style.values().length];
            try {
                iArr[MessageData.Style.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MessageData.Style.Read.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Message$lambda$4(MessageData messageData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Message(messageData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageFullDefaultPreview$lambda$9(int i, Composer composer, int i2) {
        MessageFullDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageFullReadPreview$lambda$10(int i, Composer composer, int i2) {
        MessageFullReadPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageNoIconDefaultPreview$lambda$12(int i, Composer composer, int i2) {
        MessageNoIconDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageNoIconNoTextDefaultPreview$lambda$18(int i, Composer composer, int i2) {
        MessageNoIconNoTextDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageNoIconNoTextReadPreview$lambda$19(int i, Composer composer, int i2) {
        MessageNoIconNoTextReadPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageNoIconReadPreview$lambda$13(int i, Composer composer, int i2) {
        MessageNoIconReadPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageNoTextDefaultPreview$lambda$15(int i, Composer composer, int i2) {
        MessageNoTextDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageNoTextReadPreview$lambda$16(int i, Composer composer, int i2) {
        MessageNoTextReadPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$7(MessageData messageData, int i, Composer composer, int i2) {
        Preview(messageData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Message(final MessageData data, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        long m12644getGradient00d7_KjU;
        long m12644getGradient00d7_KjU2;
        int i4;
        int i5;
        Modifier modifier3;
        String str;
        String str2;
        int i6;
        long m12568getStrong0d7_KjU;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-1416135166);
        ComposerKt.sourceInformation(startRestartGroup, "C(Message)N(data,modifier)37@1392L6,49@2005L12,50@2064L6,35@1326L2323:Message.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            boolean z = false;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1416135166, i3, -1, "com.moneyfarm.ds.composables.Message (Message.kt:34)");
                }
                Modifier clip = ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium());
                int i8 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                if (i8 == 1) {
                    startRestartGroup.startReplaceGroup(598748171);
                    ComposerKt.sourceInformation(startRestartGroup, "40@1532L6");
                    m12644getGradient00d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getTertiary().m12644getGradient00d7_KjU();
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (i8 != 2) {
                        startRestartGroup.startReplaceGroup(598744995);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(598751177);
                    ComposerKt.sourceInformation(startRestartGroup, "41@1625L6");
                    m12644getGradient00d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSecondary().m12634getRegular0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                }
                Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(clip, m12644getGradient00d7_KjU, null, 2, null);
                int i9 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                if (i9 == 1) {
                    startRestartGroup.startReplaceGroup(598757291);
                    ComposerKt.sourceInformation(startRestartGroup, "46@1817L6");
                    m12644getGradient00d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getTertiary().m12644getGradient00d7_KjU();
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (i9 != 2) {
                        startRestartGroup.startReplaceGroup(598754117);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(598760423);
                    ComposerKt.sourceInformation(startRestartGroup, "47@1910L6");
                    m12644getGradient00d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                }
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(ClickableKt.m687clickableoSLSa3U$default(BorderKt.m658borderxT4_qwU(m646backgroundbw27NRU$default, CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), m12644getGradient00d7_KjU2, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), false, null, null, null, data.getOnClick(), 15, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier4 = companion;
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
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -777289068, "C69@2673L641,89@3324L10,90@3343L300:Message.kt#o4hur0");
                IconInterface icon = data.getIcon();
                if (icon != null) {
                    startRestartGroup.startReplaceGroup(-777308878);
                    ComposerKt.sourceInformation(startRestartGroup, "*60@2405L6,57@2287L343,66@2643L10");
                    IconInterface iconInterface = icon;
                    long m12568getStrong0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU();
                    int i10 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                    if (i10 == 1) {
                        i4 = 0;
                        z = true;
                    } else {
                        if (i10 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i4 = 0;
                    }
                    i5 = 6;
                    modifier3 = modifier4;
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    i6 = i4;
                    UniconKt.m12227UniconfWhpE4E(iconInterface, null, null, m12568getStrong0d7_KjU2, z, 0, startRestartGroup, 48, 36);
                    SpacersKt.Spacer12(startRestartGroup, i6);
                    Unit unit = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    startRestartGroup.startReplaceGroup(-777308879);
                    startRestartGroup.endReplaceGroup();
                    i5 = 6;
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    i6 = 0;
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    modifier3 = modifier4;
                }
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, Alignment.INSTANCE.getStart(), startRestartGroup, i5);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, i6));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str2);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2036429034, "C76@2899L10,77@2957L6,74@2819L190:Message.kt#o4hur0");
                TextKt.m2626Text4IGK_g(data.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i5).getInterface().getOnFeedback().m12596getLightest0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, i5).getLabel2(), startRestartGroup, 0, 0, 65530);
                startRestartGroup = startRestartGroup;
                String text = data.getText();
                if (text == null) {
                    startRestartGroup.startReplaceGroup(-2036223382);
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(-2036223381);
                    ComposerKt.sourceInformation(startRestartGroup, "*80@3063L9,83@3171L10,84@3234L6,81@3089L201");
                    SpacersKt.Spacer4(startRestartGroup, i6);
                    TextKt.m2626Text4IGK_g(text, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i5).getInterface().getOnFeedback().m12596getLightest0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, i5).getFooter1(), startRestartGroup, 0, 0, 65530);
                    startRestartGroup = startRestartGroup;
                    Unit unit3 = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SpacersKt.Spacer12(startRestartGroup, i6);
                int i11 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                if (i11 == 1) {
                    startRestartGroup.startReplaceGroup(-25034524);
                    ComposerKt.sourceInformation(startRestartGroup, "93@3490L6");
                    m12568getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i5).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (i11 != 2) {
                        startRestartGroup.startReplaceGroup(-25037891);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-25031612);
                    ComposerKt.sourceInformation(startRestartGroup, "94@3586L6");
                    m12568getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i5).getInterface().getNeutral().m12588getStrong0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                }
                ChevronKt.m11403ChevronFNF3uiM(null, null, m12568getStrong0d7_KjU, startRestartGroup, 6, 2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Message$lambda$4;
                        Message$lambda$4 = MessageKt.Message$lambda$4(MessageData.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Message$lambda$4;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        boolean z2 = false;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void Preview(final MessageData data, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-1702953052);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(data)102@3726L218,102@3711L233:Message.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1702953052, i2, -1, "com.moneyfarm.ds.composables.Preview (Message.kt:101)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(249269160, true, new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6;
                    Preview$lambda$6 = MessageKt.Preview$lambda$6(MessageData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$7;
                    Preview$lambda$7 = MessageKt.Preview$lambda$7(MessageData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6(final MessageData messageData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C103@3744L194,103@3736L202:Message.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(249269160, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (Message.kt:103)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1778815516, true, new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6$lambda$5;
                    Preview$lambda$6$lambda$5 = MessageKt.Preview$lambda$6$lambda$5(MessageData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6$lambda$5(MessageData messageData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@3758L170:Message.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1778815516, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (Message.kt:104)");
            }
            Message(messageData, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final MessageData messageFullData(MessageData.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new MessageData(style, "Message title", "Message text", HugeIcons.INSTANCE.getIcon("information-circle"), new Function0() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        });
    }

    public static final void MessageFullDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-710643814);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageFullDefaultPreview)126@4291L66:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-710643814, i, -1, "com.moneyfarm.ds.composables.MessageFullDefaultPreview (Message.kt:125)");
            }
            Preview(messageFullData(MessageData.Style.Default), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageFullDefaultPreview$lambda$9;
                    MessageFullDefaultPreview$lambda$9 = MessageKt.MessageFullDefaultPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageFullDefaultPreview$lambda$9;
                }
            });
        }
    }

    public static final void MessageFullReadPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2116718847);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageFullReadPreview)133@4501L63:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2116718847, i, -1, "com.moneyfarm.ds.composables.MessageFullReadPreview (Message.kt:132)");
            }
            Preview(messageFullData(MessageData.Style.Read), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageFullReadPreview$lambda$10;
                    MessageFullReadPreview$lambda$10 = MessageKt.MessageFullReadPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageFullReadPreview$lambda$10;
                }
            });
        }
    }

    public static final MessageData messageNoIconData(MessageData.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new MessageData(style, "Message title", "Message text", null, new Function0() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 8, null);
    }

    public static final void MessageNoIconDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1270362769);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageNoIconDefaultPreview)147@4875L68:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1270362769, i, -1, "com.moneyfarm.ds.composables.MessageNoIconDefaultPreview (Message.kt:146)");
            }
            Preview(messageNoIconData(MessageData.Style.Default), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageNoIconDefaultPreview$lambda$12;
                    MessageNoIconDefaultPreview$lambda$12 = MessageKt.MessageNoIconDefaultPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageNoIconDefaultPreview$lambda$12;
                }
            });
        }
    }

    public static final void MessageNoIconReadPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(312413002);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageNoIconReadPreview)154@5089L65:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(312413002, i, -1, "com.moneyfarm.ds.composables.MessageNoIconReadPreview (Message.kt:153)");
            }
            Preview(messageNoIconData(MessageData.Style.Read), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageNoIconReadPreview$lambda$13;
                    MessageNoIconReadPreview$lambda$13 = MessageKt.MessageNoIconReadPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageNoIconReadPreview$lambda$13;
                }
            });
        }
    }

    public static final MessageData messageNoTextData(MessageData.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new MessageData(style, "Message title", null, HugeIcons.INSTANCE.getIcon("information-circle"), new Function0() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 4, null);
    }

    public static final void MessageNoTextDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1741966021);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageNoTextDefaultPreview)168@5478L68:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1741966021, i, -1, "com.moneyfarm.ds.composables.MessageNoTextDefaultPreview (Message.kt:167)");
            }
            Preview(messageNoTextData(MessageData.Style.Default), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageNoTextDefaultPreview$lambda$15;
                    MessageNoTextDefaultPreview$lambda$15 = MessageKt.MessageNoTextDefaultPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageNoTextDefaultPreview$lambda$15;
                }
            });
        }
    }

    public static final void MessageNoTextReadPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(223155966);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageNoTextReadPreview)175@5692L65:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(223155966, i, -1, "com.moneyfarm.ds.composables.MessageNoTextReadPreview (Message.kt:174)");
            }
            Preview(messageNoTextData(MessageData.Style.Read), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageNoTextReadPreview$lambda$16;
                    MessageNoTextReadPreview$lambda$16 = MessageKt.MessageNoTextReadPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageNoTextReadPreview$lambda$16;
                }
            });
        }
    }

    public static final MessageData messageNoIconNoTextData(MessageData.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new MessageData(style, "Message title", null, null, new Function0() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 12, null);
    }

    public static final void MessageNoIconNoTextDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2089578047);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageNoIconNoTextDefaultPreview)188@6053L74:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2089578047, i, -1, "com.moneyfarm.ds.composables.MessageNoIconNoTextDefaultPreview (Message.kt:187)");
            }
            Preview(messageNoIconNoTextData(MessageData.Style.Default), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageNoIconNoTextDefaultPreview$lambda$18;
                    MessageNoIconNoTextDefaultPreview$lambda$18 = MessageKt.MessageNoIconNoTextDefaultPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageNoIconNoTextDefaultPreview$lambda$18;
                }
            });
        }
    }

    public static final void MessageNoIconNoTextReadPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(573044792);
        ComposerKt.sourceInformation(startRestartGroup, "C(MessageNoIconNoTextReadPreview)195@6279L71:Message.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(573044792, i, -1, "com.moneyfarm.ds.composables.MessageNoIconNoTextReadPreview (Message.kt:194)");
            }
            Preview(messageNoIconNoTextData(MessageData.Style.Read), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MessageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MessageNoIconNoTextReadPreview$lambda$19;
                    MessageNoIconNoTextReadPreview$lambda$19 = MessageKt.MessageNoIconNoTextReadPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MessageNoIconNoTextReadPreview$lambda$19;
                }
            });
        }
    }
}
