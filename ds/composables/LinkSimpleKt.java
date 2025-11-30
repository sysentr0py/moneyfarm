package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: LinkSimple.kt */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001am\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0003H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u00012\b\b\u0001\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010$\u001a\u0017\u0010%\u001a\u00020\u00012\b\b\u0001\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010$\u001a\u0017\u0010&\u001a\u00020\u00012\b\b\u0001\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010$¨\u0006'²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"LinkSimple", "", "label", "", "modifier", "Landroidx/compose/ui/Modifier;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "style", "Lcom/moneyfarm/ds/composables/LinkSimpleStyle;", "icon", "Lcom/moneyfarm/ds/composables/models/ButtonIcon;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "onClick", "Lkotlin/Function0;", "LinkSimple--64BRcE", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lcom/moneyfarm/ds/composables/LinkSimpleStyle;Lcom/moneyfarm/ds/composables/models/ButtonIcon;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", Device.JsonKeys.MODEL, "Lcom/moneyfarm/ds/composables/models/LinkSimpleModel;", "LinkSimple-D30ufTU", "(Lcom/moneyfarm/ds/composables/models/LinkSimpleModel;Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;II)V", "Icon", "Lcom/moneyfarm/ds/IconInterface;", "iconSize", "Landroidx/compose/ui/unit/Dp;", "tint", "Landroidx/compose/ui/graphics/Color;", "contentDescription", "Icon-9IZ8Weo", "(Lcom/moneyfarm/ds/IconInterface;FJLjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "LinkSimplePreview", "(Lcom/moneyfarm/ds/composables/LinkSimpleStyle;Landroidx/compose/runtime/Composer;I)V", "LinkSimpleWithIconLeftPreview", "LinkSimpleWithIconRightPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LinkSimpleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Icon_9IZ8Weo$lambda$10(IconInterface iconInterface, float f, long j, String str, int i, Composer composer, int i2) {
        m12064Icon9IZ8Weo(iconInterface, f, j, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimplePreview$lambda$14(LinkSimpleStyle linkSimpleStyle, int i, Composer composer, int i2) {
        LinkSimplePreview(linkSimpleStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimpleWithIconLeftPreview$lambda$18(LinkSimpleStyle linkSimpleStyle, int i, Composer composer, int i2) {
        LinkSimpleWithIconLeftPreview(linkSimpleStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimpleWithIconRightPreview$lambda$22(LinkSimpleStyle linkSimpleStyle, int i, Composer composer, int i2) {
        LinkSimpleWithIconRightPreview(linkSimpleStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimple_D30ufTU$lambda$9(LinkSimpleModel linkSimpleModel, Modifier modifier, int i, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, int i2, int i3, Composer composer, int i4) {
        m12066LinkSimpleD30ufTU(linkSimpleModel, modifier, i, horizontal, vertical, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimple__64BRcE$lambda$8(String str, Modifier modifier, int i, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, LinkSimpleStyle linkSimpleStyle, ButtonIcon buttonIcon, boolean z, Function0 function0, int i2, int i3, Composer composer, int i4) {
        m12065LinkSimple64BRcE(str, modifier, i, horizontal, vertical, linkSimpleStyle, buttonIcon, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0138  */
    /* renamed from: LinkSimple--64BRcE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12065LinkSimple64BRcE(final String label, Modifier modifier, int i, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, LinkSimpleStyle linkSimpleStyle, ButtonIcon buttonIcon, boolean z, final Function0<Unit> onClick, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        Arrangement.Horizontal horizontal2;
        int i7;
        Alignment.Vertical vertical2;
        int i8;
        int i9;
        int i10;
        Composer composer2;
        final LinkSimpleStyle linkSimpleStyle2;
        final boolean z2;
        final ButtonIcon buttonIcon2;
        final Modifier modifier3;
        final int i11;
        final Arrangement.Horizontal horizontal3;
        final Alignment.Vertical vertical3;
        ScopeUpdateScope endRestartGroup;
        boolean z3;
        ButtonIcon buttonIcon3;
        int i12;
        Arrangement.Horizontal horizontal4;
        Alignment.Vertical vertical4;
        final LinkSimpleStyle linkSimpleStyle3;
        TextStyle label2;
        long m12367getRegular0d7_KjU;
        long j;
        Composer composer3;
        int i13;
        ButtonIcon buttonIcon4 = buttonIcon;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1189846774);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinkSimple)N(label,modifier,textAlign:c#ui.text.style.TextAlign,horizontalArrangement,verticalAlignment,style,icon,enabled,onClick)48@1758L470,84@3403L995:LinkSimple.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(label) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i2 & 384) != 0) {
                if ((i3 & 4) == 0) {
                    i5 = i;
                    if (startRestartGroup.changed(i5)) {
                        i13 = 256;
                        i4 |= i13;
                    }
                } else {
                    i5 = i;
                }
                i13 = 128;
                i4 |= i13;
            } else {
                i5 = i;
            }
            i6 = i3 & 8;
            if (i6 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                horizontal2 = horizontal;
                i4 |= startRestartGroup.changed(horizontal2) ? 2048 : 1024;
                i7 = i3 & 16;
                if (i7 != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    vertical2 = vertical;
                    i4 |= startRestartGroup.changed(vertical2) ? 16384 : 8192;
                    i8 = i3 & 32;
                    int i15 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    if (i8 == 0) {
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i15 = (i2 & 262144) == 0 ? startRestartGroup.changed(linkSimpleStyle) : startRestartGroup.changedInstance(linkSimpleStyle) ? 131072 : 65536;
                        }
                        i9 = i3 & 64;
                        int i16 = 1572864;
                        if (i9 == 0) {
                            if ((i2 & 1572864) == 0) {
                                i16 = (i2 & 2097152) == 0 ? startRestartGroup.changed(buttonIcon4) : startRestartGroup.changedInstance(buttonIcon4) ? 1048576 : 524288;
                            }
                            i10 = i3 & 128;
                            if (i10 == 0) {
                                i4 |= 12582912;
                            } else if ((i2 & 12582912) == 0) {
                                i4 |= startRestartGroup.changed(z) ? 8388608 : 4194304;
                            }
                            if ((i2 & 100663296) == 0) {
                                i4 |= startRestartGroup.changedInstance(onClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                            }
                            boolean z4 = true;
                            if (!startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
                                startRestartGroup.startDefaults();
                                if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                                    startRestartGroup.skipToGroupEnd();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    z3 = z;
                                    buttonIcon3 = buttonIcon4;
                                    i12 = i5;
                                    horizontal4 = horizontal2;
                                    vertical4 = vertical2;
                                    linkSimpleStyle3 = linkSimpleStyle;
                                } else {
                                    if (i14 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                        i5 = TextAlign.INSTANCE.m8709getStarte0LSkKk();
                                    }
                                    if (i6 != 0) {
                                        horizontal2 = Arrangement.INSTANCE.getStart();
                                    }
                                    if (i7 != 0) {
                                        vertical2 = Alignment.INSTANCE.getCenterVertically();
                                    }
                                    LinkSimpleStyle.Normal normal = i8 != 0 ? LinkSimpleStyle.Normal.INSTANCE : linkSimpleStyle;
                                    if (i9 != 0) {
                                        buttonIcon4 = null;
                                    }
                                    if (i10 != 0) {
                                        buttonIcon3 = buttonIcon4;
                                        i12 = i5;
                                        horizontal4 = horizontal2;
                                        vertical4 = vertical2;
                                        z3 = true;
                                    } else {
                                        z3 = z;
                                        buttonIcon3 = buttonIcon4;
                                        i12 = i5;
                                        horizontal4 = horizontal2;
                                        vertical4 = vertical2;
                                    }
                                    linkSimpleStyle3 = normal;
                                }
                                int i17 = i4;
                                startRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1189846774, i17, -1, "com.moneyfarm.ds.composables.LinkSimple (LinkSimple.kt:47)");
                                }
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 981463564, "CC(remember):LinkSimple.kt#9igjgp");
                                if ((458752 & i17) != 131072 && ((i17 & 262144) == 0 || !startRestartGroup.changedInstance(linkSimpleStyle3))) {
                                    z4 = false;
                                }
                                Object rememberedValue = startRestartGroup.rememberedValue();
                                if (z4 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Dp LinkSimple__64BRcE$lambda$1$lambda$0;
                                            LinkSimple__64BRcE$lambda$1$lambda$0 = LinkSimpleKt.LinkSimple__64BRcE$lambda$1$lambda$0(LinkSimpleStyle.this);
                                            return LinkSimple__64BRcE$lambda$1$lambda$0;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                Lazy lazy = LazyKt.lazy((Function0) rememberedValue);
                                if (Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.Normal.INSTANCE) || Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.NormalNegative.INSTANCE)) {
                                    startRestartGroup.startReplaceGroup(981482844);
                                    ComposerKt.sourceInformation(startRestartGroup, "63@2364L10");
                                    label2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2();
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    if (!Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.Small.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallNegative.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackLight.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackLightest.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackRegular.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackStrong.INSTANCE)) {
                                        startRestartGroup.startReplaceGroup(981479581);
                                        startRestartGroup.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    startRestartGroup.startReplaceGroup(981492316);
                                    ComposerKt.sourceInformation(startRestartGroup, "70@2660L10");
                                    label2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel3();
                                    startRestartGroup.endReplaceGroup();
                                }
                                TextStyle textStyle = label2;
                                if (Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.Normal.INSTANCE) || Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.Small.INSTANCE)) {
                                    startRestartGroup.startReplaceGroup(981497565);
                                    ComposerKt.sourceInformation(startRestartGroup, "74@2806L6");
                                    m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getSecondary().m12367getRegular0d7_KjU();
                                    startRestartGroup.endReplaceGroup();
                                } else if (Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.NormalNegative.INSTANCE) || Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallNegative.INSTANCE)) {
                                    startRestartGroup.startReplaceGroup(981502108);
                                    ComposerKt.sourceInformation(startRestartGroup, "77@2940L6");
                                    m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                                    startRestartGroup.endReplaceGroup();
                                } else if (Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackLight.INSTANCE)) {
                                    startRestartGroup.startReplaceGroup(981505339);
                                    ComposerKt.sourceInformation(startRestartGroup, "79@3048L6");
                                    m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getOnFeedback().m12595getLight0d7_KjU();
                                    startRestartGroup.endReplaceGroup();
                                } else if (Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackLightest.INSTANCE)) {
                                    startRestartGroup.startReplaceGroup(981508606);
                                    ComposerKt.sourceInformation(startRestartGroup, "80@3150L6");
                                    m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getOnFeedback().m12596getLightest0d7_KjU();
                                    startRestartGroup.endReplaceGroup();
                                } else if (Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackRegular.INSTANCE)) {
                                    startRestartGroup.startReplaceGroup(981511933);
                                    ComposerKt.sourceInformation(startRestartGroup, "81@3254L6");
                                    m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getOnFeedback().m12597getRegular0d7_KjU();
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    if (!Intrinsics.areEqual(linkSimpleStyle3, LinkSimpleStyle.SmallOnFeedbackStrong.INSTANCE)) {
                                        startRestartGroup.startReplaceGroup(981494277);
                                        startRestartGroup.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    startRestartGroup.startReplaceGroup(981515196);
                                    ComposerKt.sourceInformation(startRestartGroup, "82@3356L6");
                                    m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getOnFeedback().m12598getStrong0d7_KjU();
                                    startRestartGroup.endReplaceGroup();
                                }
                                int i18 = i17 >> 6;
                                int i19 = ((i17 >> 3) & 14) | (i18 & b.p) | (i18 & 896);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal4, vertical4, startRestartGroup, (i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier2);
                                boolean z5 = z3;
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                long j2 = m12367getRegular0d7_KjU;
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
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1383035883, "C93@3740L465:LinkSimple.kt#o4hur0");
                                ButtonIcon buttonIcon5 = buttonIcon3 instanceof ButtonIcon.Left ? buttonIcon3 : null;
                                IconInterface icon = buttonIcon5 != null ? buttonIcon5.getIcon() : null;
                                if (icon == null) {
                                    startRestartGroup.startReplaceGroup(1383058635);
                                    startRestartGroup.endReplaceGroup();
                                    j = j2;
                                    composer3 = startRestartGroup;
                                } else {
                                    startRestartGroup.startReplaceGroup(1383058636);
                                    ComposerKt.sourceInformation(startRestartGroup, "*90@3617L82,91@3712L9");
                                    m12064Icon9IZ8Weo(icon, LinkSimple__64BRcE$lambda$2(lazy), j2, label, startRestartGroup, (i17 << 9) & 7168);
                                    j = j2;
                                    composer3 = startRestartGroup;
                                    SpacersKt.Spacer4(composer3, 0);
                                    Unit unit = Unit.INSTANCE;
                                    composer3.endReplaceGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                Composer composer4 = composer3;
                                Alignment.Vertical vertical5 = vertical4;
                                long j3 = j;
                                Modifier modifier4 = modifier2;
                                LinkSimpleStyle linkSimpleStyle4 = linkSimpleStyle3;
                                ButtonIcon buttonIcon6 = buttonIcon3;
                                Arrangement.Horizontal horizontal5 = horizontal4;
                                TextKt.m2626Text4IGK_g(label, rowScopeInstance.weight(ClickableKt.m687clickableoSLSa3U$default(Modifier.INSTANCE, z5, label, Role.m8022boximpl(Role.INSTANCE.m8029getButtono7Vup1c()), null, onClick, 8, null), 1.0f, false), j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, TextDecoration.INSTANCE.getUnderline(), TextAlign.m8697boximpl(i12), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer4, (i17 & 14) | 100663296 | ((i17 << 21) & 1879048192), 0, 64760);
                                ButtonIcon buttonIcon7 = buttonIcon6 instanceof ButtonIcon.Right ? buttonIcon6 : null;
                                IconInterface icon2 = buttonIcon7 != null ? buttonIcon7.getIcon() : null;
                                if (icon2 == null) {
                                    composer4.startReplaceGroup(1383714347);
                                    composer4.endReplaceGroup();
                                    composer2 = composer4;
                                } else {
                                    composer4.startReplaceGroup(1383714348);
                                    ComposerKt.sourceInformation(composer4, "*109@4278L9,110@4300L82");
                                    SpacersKt.Spacer4(composer4, 0);
                                    m12064Icon9IZ8Weo(icon2, LinkSimple__64BRcE$lambda$2(lazy), j3, label, composer4, (i17 << 9) & 7168);
                                    composer2 = composer4;
                                    Unit unit3 = Unit.INSTANCE;
                                    composer2.endReplaceGroup();
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                buttonIcon2 = buttonIcon6;
                                i11 = i12;
                                z2 = z5;
                                horizontal3 = horizontal5;
                                modifier3 = modifier4;
                                linkSimpleStyle2 = linkSimpleStyle4;
                                vertical3 = vertical5;
                            } else {
                                composer2 = startRestartGroup;
                                composer2.skipToGroupEnd();
                                linkSimpleStyle2 = linkSimpleStyle;
                                z2 = z;
                                buttonIcon2 = buttonIcon4;
                                modifier3 = modifier2;
                                i11 = i5;
                                horizontal3 = horizontal2;
                                vertical3 = vertical2;
                            }
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit LinkSimple__64BRcE$lambda$8;
                                        LinkSimple__64BRcE$lambda$8 = LinkSimpleKt.LinkSimple__64BRcE$lambda$8(label, modifier3, i11, horizontal3, vertical3, linkSimpleStyle2, buttonIcon2, z2, onClick, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                        return LinkSimple__64BRcE$lambda$8;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i4 |= i16;
                        i10 = i3 & 128;
                        if (i10 == 0) {
                        }
                        if ((i2 & 100663296) == 0) {
                        }
                        boolean z42 = true;
                        if (!startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i4 |= i15;
                    i9 = i3 & 64;
                    int i162 = 1572864;
                    if (i9 == 0) {
                    }
                    i4 |= i162;
                    i10 = i3 & 128;
                    if (i10 == 0) {
                    }
                    if ((i2 & 100663296) == 0) {
                    }
                    boolean z422 = true;
                    if (!startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                vertical2 = vertical;
                i8 = i3 & 32;
                int i152 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                if (i8 == 0) {
                }
                i4 |= i152;
                i9 = i3 & 64;
                int i1622 = 1572864;
                if (i9 == 0) {
                }
                i4 |= i1622;
                i10 = i3 & 128;
                if (i10 == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                boolean z4222 = true;
                if (!startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            horizontal2 = horizontal;
            i7 = i3 & 16;
            if (i7 != 0) {
            }
            vertical2 = vertical;
            i8 = i3 & 32;
            int i1522 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if (i8 == 0) {
            }
            i4 |= i1522;
            i9 = i3 & 64;
            int i16222 = 1572864;
            if (i9 == 0) {
            }
            i4 |= i16222;
            i10 = i3 & 128;
            if (i10 == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            boolean z42222 = true;
            if (!startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 384) != 0) {
        }
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        horizontal2 = horizontal;
        i7 = i3 & 16;
        if (i7 != 0) {
        }
        vertical2 = vertical;
        i8 = i3 & 32;
        int i15222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if (i8 == 0) {
        }
        i4 |= i15222;
        i9 = i3 & 64;
        int i162222 = 1572864;
        if (i9 == 0) {
        }
        i4 |= i162222;
        i10 = i3 & 128;
        if (i10 == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        boolean z422222 = true;
        if (!startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final float LinkSimple__64BRcE$lambda$2(Lazy<Dp> lazy) {
        return lazy.getValue().m8862unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dp LinkSimple__64BRcE$lambda$1$lambda$0(LinkSimpleStyle linkSimpleStyle) {
        float m12337getUniconSmallD9Ej5fM;
        if (Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.Normal.INSTANCE) || Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.NormalNegative.INSTANCE)) {
            m12337getUniconSmallD9Ej5fM = Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM();
        } else {
            if (!Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.Small.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.SmallNegative.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.SmallOnFeedbackLight.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.SmallOnFeedbackLightest.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.SmallOnFeedbackRegular.INSTANCE) && !Intrinsics.areEqual(linkSimpleStyle, LinkSimpleStyle.SmallOnFeedbackStrong.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            m12337getUniconSmallD9Ej5fM = Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM();
        }
        return Dp.m8846boximpl(m12337getUniconSmallD9Ej5fM);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005d  */
    /* renamed from: LinkSimple-D30ufTU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12066LinkSimpleD30ufTU(final LinkSimpleModel model, Modifier modifier, int i, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        Arrangement.Horizontal horizontal2;
        int i7;
        Alignment.Vertical vertical2;
        Composer composer2;
        final Modifier modifier3;
        final int i8;
        final Arrangement.Horizontal horizontal3;
        ScopeUpdateScope endRestartGroup;
        int i9;
        Modifier modifier4;
        Arrangement.Horizontal horizontal4;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer startRestartGroup = composer.startRestartGroup(1664697640);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinkSimple)N(model,modifier,textAlign:c#ui.text.style.TextAlign,horizontalArrangement,verticalAlignment)122@4683L289:LinkSimple.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(model) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i2 & 384) != 0) {
                if ((i3 & 4) == 0) {
                    i5 = i;
                    if (startRestartGroup.changed(i5)) {
                        i11 = 256;
                        i4 |= i11;
                    }
                } else {
                    i5 = i;
                }
                i11 = 128;
                i4 |= i11;
            } else {
                i5 = i;
            }
            i6 = i3 & 8;
            if (i6 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                horizontal2 = horizontal;
                i4 |= startRestartGroup.changed(horizontal2) ? 2048 : 1024;
                i7 = i3 & 16;
                if (i7 != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    vertical2 = vertical;
                    i4 |= startRestartGroup.changed(vertical2) ? 16384 : 8192;
                    if (!startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                            startRestartGroup.skipToGroupEnd();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            modifier4 = modifier2;
                            horizontal4 = horizontal2;
                            i10 = i5;
                        } else {
                            Modifier.Companion companion = i12 != 0 ? Modifier.INSTANCE : modifier2;
                            if ((i3 & 4) != 0) {
                                i9 = TextAlign.INSTANCE.m8709getStarte0LSkKk();
                                i4 &= -897;
                            } else {
                                i9 = i5;
                            }
                            if (i6 != 0) {
                                horizontal2 = Arrangement.INSTANCE.getStart();
                            }
                            if (i7 != 0) {
                                modifier4 = companion;
                                vertical2 = Alignment.INSTANCE.getCenterVertically();
                            } else {
                                modifier4 = companion;
                            }
                            horizontal4 = horizontal2;
                            i10 = i9;
                        }
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1664697640, i4, -1, "com.moneyfarm.ds.composables.LinkSimple (LinkSimple.kt:122)");
                        }
                        composer2 = startRestartGroup;
                        m12065LinkSimple64BRcE(model.getLabel(), modifier4, i10, horizontal4, vertical2, model.getStyle(), model.getIcon(), model.getEnabled(), model.getOnClick(), composer2, i4 & 65520, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        i8 = i10;
                        horizontal3 = horizontal4;
                    } else {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        i8 = i5;
                        horizontal3 = horizontal2;
                    }
                    final Alignment.Vertical vertical3 = vertical2;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit LinkSimple_D30ufTU$lambda$9;
                                LinkSimple_D30ufTU$lambda$9 = LinkSimpleKt.LinkSimple_D30ufTU$lambda$9(LinkSimpleModel.this, modifier3, i8, horizontal3, vertical3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                return LinkSimple_D30ufTU$lambda$9;
                            }
                        });
                        return;
                    }
                    return;
                }
                vertical2 = vertical;
                if (!startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
                }
                final Alignment.Vertical vertical32 = vertical2;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            horizontal2 = horizontal;
            i7 = i3 & 16;
            if (i7 != 0) {
            }
            vertical2 = vertical;
            if (!startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
            }
            final Alignment.Vertical vertical322 = vertical2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 384) != 0) {
        }
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        horizontal2 = horizontal;
        i7 = i3 & 16;
        if (i7 != 0) {
        }
        vertical2 = vertical;
        if (!startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
        }
        final Alignment.Vertical vertical3222 = vertical2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* renamed from: Icon-9IZ8Weo, reason: not valid java name */
    private static final void m12064Icon9IZ8Weo(final IconInterface iconInterface, final float f, final long j, final String str, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(964047885);
        ComposerKt.sourceInformation(startRestartGroup, "C(Icon)N(icon,iconSize:c#ui.unit.Dp,tint:c#ui.graphics.Color,contentDescription)136@5085L147:LinkSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(iconInterface) : startRestartGroup.changedInstance(iconInterface) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(str) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(964047885, i2, -1, "com.moneyfarm.ds.composables.Icon (LinkSimple.kt:135)");
            }
            UniconKt.m12227UniconfWhpE4E(iconInterface, str, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, f), j, false, 0, startRestartGroup, (i2 & 14) | ((i2 >> 6) & b.p) | ((i2 << 3) & 7168), 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Icon_9IZ8Weo$lambda$10;
                    Icon_9IZ8Weo$lambda$10 = LinkSimpleKt.Icon_9IZ8Weo$lambda$10(IconInterface.this, f, j, str, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Icon_9IZ8Weo$lambda$10;
                }
            });
        }
    }

    public static final void LinkSimplePreview(@PreviewParameter(provider = LinkStyleProvider.class) final LinkSimpleStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-1834742065);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinkSimplePreview)N(style)175@6404L64,175@6389L79:LinkSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(style) : startRestartGroup.changedInstance(style) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1834742065, i2, -1, "com.moneyfarm.ds.composables.LinkSimplePreview (LinkSimple.kt:174)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1145533621, true, new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkSimplePreview$lambda$13;
                    LinkSimplePreview$lambda$13 = LinkSimpleKt.LinkSimplePreview$lambda$13(LinkSimpleStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkSimplePreview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkSimplePreview$lambda$14;
                    LinkSimplePreview$lambda$14 = LinkSimpleKt.LinkSimplePreview$lambda$14(LinkSimpleStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkSimplePreview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimplePreview$lambda$13(LinkSimpleStyle linkSimpleStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C176@6460L2,176@6414L48:LinkSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1145533621, i, -1, "com.moneyfarm.ds.composables.LinkSimplePreview.<anonymous> (LinkSimple.kt:176)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1346180211, "CC(remember):LinkSimple.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m12065LinkSimple64BRcE("Click me", null, 0, null, null, linkSimpleStyle, null, false, (Function0) rememberedValue, composer, 100663302, 222);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void LinkSimpleWithIconLeftPreview(@PreviewParameter(provider = LinkStyleProvider.class) final LinkSimpleStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-347792651);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinkSimpleWithIconLeftPreview)N(style)187@6726L116,187@6711L131:LinkSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(style) : startRestartGroup.changedInstance(style) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-347792651, i2, -1, "com.moneyfarm.ds.composables.LinkSimpleWithIconLeftPreview (LinkSimple.kt:186)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(351714673, true, new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkSimpleWithIconLeftPreview$lambda$17;
                    LinkSimpleWithIconLeftPreview$lambda$17 = LinkSimpleKt.LinkSimpleWithIconLeftPreview$lambda$17(LinkSimpleStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkSimpleWithIconLeftPreview$lambda$17;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkSimpleWithIconLeftPreview$lambda$18;
                    LinkSimpleWithIconLeftPreview$lambda$18 = LinkSimpleKt.LinkSimpleWithIconLeftPreview$lambda$18(LinkSimpleStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkSimpleWithIconLeftPreview$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimpleWithIconLeftPreview$lambda$17(LinkSimpleStyle linkSimpleStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C188@6834L2,188@6736L100:LinkSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(351714673, i, -1, "com.moneyfarm.ds.composables.LinkSimpleWithIconLeftPreview.<anonymous> (LinkSimple.kt:188)");
            }
            ButtonIcon.Left left = new ButtonIcon.Left(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            ComposerKt.sourceInformationMarkerStart(composer, -1304612173, "CC(remember):LinkSimple.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m12065LinkSimple64BRcE("Click me", null, 0, null, null, linkSimpleStyle, left, false, (Function0) rememberedValue, composer, 100663302, 158);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void LinkSimpleWithIconRightPreview(@PreviewParameter(provider = LinkStyleProvider.class) final LinkSimpleStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-1319648520);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinkSimpleWithIconRightPreview)N(style)199@7101L117,199@7086L132:LinkSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(style) : startRestartGroup.changedInstance(style) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1319648520, i2, -1, "com.moneyfarm.ds.composables.LinkSimpleWithIconRightPreview (LinkSimple.kt:198)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1109757956, true, new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkSimpleWithIconRightPreview$lambda$21;
                    LinkSimpleWithIconRightPreview$lambda$21 = LinkSimpleKt.LinkSimpleWithIconRightPreview$lambda$21(LinkSimpleStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkSimpleWithIconRightPreview$lambda$21;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkSimpleWithIconRightPreview$lambda$22;
                    LinkSimpleWithIconRightPreview$lambda$22 = LinkSimpleKt.LinkSimpleWithIconRightPreview$lambda$22(LinkSimpleStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkSimpleWithIconRightPreview$lambda$22;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimpleWithIconRightPreview$lambda$21(LinkSimpleStyle linkSimpleStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C200@7210L2,200@7111L101:LinkSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1109757956, i, -1, "com.moneyfarm.ds.composables.LinkSimpleWithIconRightPreview.<anonymous> (LinkSimple.kt:200)");
            }
            ButtonIcon.Right right = new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            ComposerKt.sourceInformationMarkerStart(composer, -1325502818, "CC(remember):LinkSimple.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.LinkSimpleKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m12065LinkSimple64BRcE("Click me", null, 0, null, null, linkSimpleStyle, right, false, (Function0) rememberedValue, composer, 100663302, 158);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
