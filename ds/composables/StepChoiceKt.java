package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.StatusIcon;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: StepChoice.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\u001au\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00012\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010#\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010%\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010&\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010'\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010(\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010)\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010*\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010,\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010-\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010.\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010/\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u00100\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u00101\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u00102\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u00103\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u00104\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u00105\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u00106\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0017¨\u00067"}, d2 = {"StepChoice", "", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lcom/moneyfarm/ds/components/models/Illustration;", "title", "", "subtitle", "caption", "statusIcon", "Lcom/moneyfarm/ds/composables/StatusIcon;", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/components/models/Illustration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/StatusIcon;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StepChoiceFullContent", "(Landroidx/compose/runtime/Composer;I)V", "StepChoiceFullPreview", "StepChoiceFullWithDrawableIconContent", "StepChoiceFullWithDrawableIconPreview", "StepChoiceFullLongContent", "StepChoiceFullLongPreview", "StepChoiceFullWithCheckboxFilledContent", "StepChoiceFullWithCheckboxFilledPreview", "StepChoiceFullWithCheckboxPartialContent", "StepChoiceFullWithCheckboxPartialPreview", "StepChoiceFullWithCheckboxEmptyContent", "StepChoiceFullWithCheckboxEmptyPreview", "StepChoiceFullWithRadioCheckedContent", "StepChoiceFullWithRadioCheckedPreview", "StepChoiceFullWithRadioEmptyContent", "StepChoiceFullWithRadioEmptyPreview", "StepChoiceNoIconContent", "StepChoiceNoIconPreview", "StepChoiceNoChevronContent", "StepChoiceNoChevronPreview", "StepChoiceNoTitleContent", "StepChoiceNoTitlePreview", "StepChoiceNoSubtitleContent", "StepChoiceNoSubtitlePreview", "StepChoiceNoCaptionContent", "StepChoiceNoCaptionPreview", "StepChoiceNoSubtitleNoCaptionContent", "StepChoiceNoSubtitleNoCaptionPreview", "StepChoiceNoTitleNoCaptionContent", "StepChoiceNoTitleNoCaptionPreview", "StepChoiceNoTitleNoSubtitleContent", "StepChoiceNoTitleNoSubtitlePreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StepChoiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$21(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoice$lambda$17(Modifier modifier, Illustration illustration, String str, String str2, String str3, StatusIcon statusIcon, List list, Function0 function0, int i, int i2, Composer composer, int i3) {
        StepChoice(modifier, illustration, str, str2, str3, statusIcon, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullContent$lambda$22(int i, Composer composer, int i2) {
        StepChoiceFullContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullLongContent$lambda$28(int i, Composer composer, int i2) {
        StepChoiceFullLongContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullLongPreview$lambda$29(int i, Composer composer, int i2) {
        StepChoiceFullLongPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullPreview$lambda$23(int i, Composer composer, int i2) {
        StepChoiceFullPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithCheckboxEmptyContent$lambda$34(int i, Composer composer, int i2) {
        StepChoiceFullWithCheckboxEmptyContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithCheckboxEmptyPreview$lambda$35(int i, Composer composer, int i2) {
        StepChoiceFullWithCheckboxEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithCheckboxFilledContent$lambda$30(int i, Composer composer, int i2) {
        StepChoiceFullWithCheckboxFilledContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithCheckboxFilledPreview$lambda$31(int i, Composer composer, int i2) {
        StepChoiceFullWithCheckboxFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithCheckboxPartialContent$lambda$32(int i, Composer composer, int i2) {
        StepChoiceFullWithCheckboxPartialContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithCheckboxPartialPreview$lambda$33(int i, Composer composer, int i2) {
        StepChoiceFullWithCheckboxPartialPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithDrawableIconContent$lambda$24(int i, Composer composer, int i2) {
        StepChoiceFullWithDrawableIconContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithDrawableIconPreview$lambda$25(int i, Composer composer, int i2) {
        StepChoiceFullWithDrawableIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithRadioCheckedContent$lambda$36(int i, Composer composer, int i2) {
        StepChoiceFullWithRadioCheckedContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithRadioCheckedPreview$lambda$37(int i, Composer composer, int i2) {
        StepChoiceFullWithRadioCheckedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithRadioEmptyContent$lambda$38(int i, Composer composer, int i2) {
        StepChoiceFullWithRadioEmptyContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceFullWithRadioEmptyPreview$lambda$39(int i, Composer composer, int i2) {
        StepChoiceFullWithRadioEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoCaptionContent$lambda$48(int i, Composer composer, int i2) {
        StepChoiceNoCaptionContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoCaptionPreview$lambda$49(int i, Composer composer, int i2) {
        StepChoiceNoCaptionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoChevronContent$lambda$42(int i, Composer composer, int i2) {
        StepChoiceNoChevronContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoChevronPreview$lambda$43(int i, Composer composer, int i2) {
        StepChoiceNoChevronPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoIconContent$lambda$40(int i, Composer composer, int i2) {
        StepChoiceNoIconContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoIconPreview$lambda$41(int i, Composer composer, int i2) {
        StepChoiceNoIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoSubtitleContent$lambda$46(int i, Composer composer, int i2) {
        StepChoiceNoSubtitleContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoSubtitleNoCaptionContent$lambda$50(int i, Composer composer, int i2) {
        StepChoiceNoSubtitleNoCaptionContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoSubtitleNoCaptionPreview$lambda$51(int i, Composer composer, int i2) {
        StepChoiceNoSubtitleNoCaptionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoSubtitlePreview$lambda$47(int i, Composer composer, int i2) {
        StepChoiceNoSubtitlePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoTitleContent$lambda$44(int i, Composer composer, int i2) {
        StepChoiceNoTitleContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoTitleNoCaptionContent$lambda$52(int i, Composer composer, int i2) {
        StepChoiceNoTitleNoCaptionContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoTitleNoCaptionPreview$lambda$53(int i, Composer composer, int i2) {
        StepChoiceNoTitleNoCaptionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoTitleNoSubtitleContent$lambda$54(int i, Composer composer, int i2) {
        StepChoiceNoTitleNoSubtitleContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoTitleNoSubtitlePreview$lambda$55(int i, Composer composer, int i2) {
        StepChoiceNoTitleNoSubtitlePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoiceNoTitlePreview$lambda$45(int i, Composer composer, int i2) {
        StepChoiceNoTitlePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x060e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StepChoice(Modifier modifier, Illustration illustration, String str, String str2, String str3, StatusIcon statusIcon, List<Tag> list, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Illustration illustration2;
        int i4;
        String str4;
        int i5;
        String str5;
        int i6;
        String str6;
        int i7;
        int i8;
        int i9;
        int i10;
        Composer composer2;
        final StatusIcon statusIcon2;
        final Function0<Unit> function02;
        final Modifier modifier3;
        final Illustration illustration3;
        final String str7;
        final String str8;
        final String str9;
        final List<Tag> list2;
        ScopeUpdateScope endRestartGroup;
        Pair<Color, CardBorder> pair;
        Pair<Color, CardBorder> cardColors;
        Color first;
        long m6114unboximpl;
        CardBorder second;
        int i11;
        BorderStroke borderStroke;
        Function0<Unit> function03;
        int hashCode;
        Composer m5397constructorimpl;
        Composer composer3;
        final List<Tag> list3;
        String str10;
        RowScopeInstance rowScopeInstance;
        int hashCode2;
        Composer m5397constructorimpl2;
        boolean z;
        String str11;
        String str12;
        String str13;
        Composer startRestartGroup = composer.startRestartGroup(-1482210347);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoice)N(modifier,icon,title,subtitle,caption,statusIcon,tags,onClick)66@2617L6,70@2772L6,64@2551L3931:StepChoice.kt#o4hur0");
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            illustration2 = illustration;
            i3 |= startRestartGroup.changed(illustration2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                str4 = str;
                i3 |= startRestartGroup.changed(str4) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    str5 = str2;
                    i3 |= startRestartGroup.changed(str5) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        str6 = str3;
                        i3 |= startRestartGroup.changed(str6) ? 16384 : 8192;
                        i7 = i2 & 32;
                        int i14 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        if (i7 == 0) {
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i14 = (i & 262144) == 0 ? startRestartGroup.changed(statusIcon) : startRestartGroup.changedInstance(statusIcon) ? 131072 : 65536;
                            }
                            i8 = i2 & 64;
                            if (i8 == 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                i3 |= startRestartGroup.changedInstance(list) ? 1048576 : 524288;
                            }
                            i9 = i2 & 128;
                            if (i9 == 0) {
                                i3 |= 12582912;
                            } else if ((i & 12582912) == 0) {
                                i10 = i9;
                                i3 |= startRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
                                if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                                    composer2 = startRestartGroup;
                                    composer2.skipToGroupEnd();
                                    statusIcon2 = statusIcon;
                                    function02 = function0;
                                    modifier3 = modifier2;
                                    illustration3 = illustration2;
                                    str7 = str4;
                                    str8 = str5;
                                    str9 = str6;
                                    list2 = list;
                                } else {
                                    Modifier.Companion companion = i12 != 0 ? Modifier.INSTANCE : modifier2;
                                    if (i13 != 0) {
                                        illustration2 = null;
                                    }
                                    str7 = i4 != 0 ? null : str4;
                                    str8 = i5 != 0 ? null : str5;
                                    String str14 = i6 != 0 ? null : str6;
                                    StatusIcon.Chevron chevron = i7 != 0 ? StatusIcon.Chevron.INSTANCE : statusIcon;
                                    List<Tag> emptyList = i8 != 0 ? CollectionsKt.emptyList() : list;
                                    Function0<Unit> function04 = i10 != 0 ? null : function0;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1482210347, i3, -1, "com.moneyfarm.ds.composables.StepChoice (StepChoice.kt:51)");
                                    }
                                    startRestartGroup.startReplaceGroup(1525017204);
                                    ComposerKt.sourceInformation(startRestartGroup, "");
                                    boolean z2 = chevron instanceof StatusIcon.Checkbox;
                                    if (z2) {
                                        startRestartGroup.startReplaceGroup(1525013345);
                                        ComposerKt.sourceInformation(startRestartGroup, "53@2116L12");
                                        cardColors = TickersKt.cardColors(((StatusIcon.Checkbox) chevron).getState(), startRestartGroup, 0);
                                        startRestartGroup.endReplaceGroup();
                                    } else if (chevron instanceof StatusIcon.Radio) {
                                        startRestartGroup.startReplaceGroup(1525015361);
                                        ComposerKt.sourceInformation(startRestartGroup, "54@2179L12");
                                        cardColors = TickersKt.cardColors(((StatusIcon.Radio) chevron).getChecked(), startRestartGroup, 0);
                                        startRestartGroup.endReplaceGroup();
                                    } else {
                                        startRestartGroup.startReplaceGroup(1525016289);
                                        startRestartGroup.endReplaceGroup();
                                        pair = TuplesKt.to(null, null);
                                        first = pair.getFirst();
                                        if (first != null) {
                                            startRestartGroup.startReplaceGroup(-966087223);
                                            ComposerKt.sourceInformation(startRestartGroup, "57@2269L6");
                                            m6114unboximpl = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                                            startRestartGroup.endReplaceGroup();
                                        } else {
                                            startRestartGroup.startReplaceGroup(-966088711);
                                            startRestartGroup.endReplaceGroup();
                                            m6114unboximpl = first.m6114unboximpl();
                                        }
                                        Color m6094boximpl = Color.m6094boximpl(m6114unboximpl);
                                        second = pair.getSecond();
                                        if (!(second instanceof CardBorder.Custom)) {
                                            startRestartGroup.startReplaceGroup(-966084434);
                                            ComposerKt.sourceInformation(startRestartGroup, "58@2377L12");
                                            borderStroke = ((CardBorder.Custom) second).getBorderStroke(startRestartGroup, 0);
                                            startRestartGroup.endReplaceGroup();
                                        } else if (second instanceof CardBorder.Default) {
                                            startRestartGroup.startReplaceGroup(-966082610);
                                            ComposerKt.sourceInformation(startRestartGroup, "59@2434L12");
                                            borderStroke = ((CardBorder.Default) second).getBorderStroke(startRestartGroup, 0);
                                            startRestartGroup.endReplaceGroup();
                                        } else {
                                            if (!(second instanceof CardBorder.None) && second != null) {
                                                startRestartGroup.startReplaceGroup(-966086608);
                                                startRestartGroup.endReplaceGroup();
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            startRestartGroup.startReplaceGroup(-966079922);
                                            ComposerKt.sourceInformation(startRestartGroup, "61@2518L12");
                                            i11 = 6;
                                            borderStroke = CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6);
                                            startRestartGroup.endReplaceGroup();
                                            Pair pair2 = TuplesKt.to(m6094boximpl, borderStroke);
                                            startRestartGroup.endReplaceGroup();
                                            Modifier border = BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i11).getMedium()), ((Color) pair2.component1()).m6114unboximpl(), null, 2, null), (BorderStroke) pair2.component2(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i11).getMedium());
                                            if (function04 == null) {
                                                function03 = function04;
                                            } else {
                                                Function0<Unit> function05 = function04;
                                                border = ClickableKt.m687clickableoSLSa3U$default(border, false, null, null, null, function05, 15, null);
                                                function03 = function05;
                                            }
                                            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(border, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN4);
                                            Modifier modifier4 = companion;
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
                                            m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                                            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                            }
                                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 21344643, "C107@4007L2177:StepChoice.kt#o4hur0");
                                            if (illustration2 instanceof Illustration.Drawable) {
                                                startRestartGroup.startReplaceGroup(21306016);
                                                ComposerKt.sourceInformation(startRestartGroup, "89@3452L25,87@3333L209");
                                                Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12332getStepChoiceIconSizeD9Ej5fM());
                                                Painter painterResource = PainterResources_androidKt.painterResource(((Illustration.Drawable) illustration2).m11297unboximpl(), startRestartGroup, 0);
                                                rowScopeInstance = rowScopeInstance2;
                                                list3 = emptyList;
                                                str10 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                                ImageKt.Image(painterResource, (String) null, m1273size3ABfNKs, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 432, MenuKt.InTransitionDuration);
                                                composer3 = startRestartGroup;
                                                composer3.endReplaceGroup();
                                            } else {
                                                List<Tag> list4 = emptyList;
                                                composer3 = startRestartGroup;
                                                list3 = list4;
                                                str10 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                                rowScopeInstance = rowScopeInstance2;
                                                if (illustration2 instanceof Illustration.Icon) {
                                                    composer3.startReplaceGroup(21585667);
                                                    ComposerKt.sourceInformation(composer3, "98@3769L6,99@3858L6,95@3612L302");
                                                    UniconKt.m12228UniconWithRoundBGlqbfp2Q(((Illustration.Icon) illustration2).m11304unboximpl(), null, null, MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer3, 48, 212);
                                                    composer3 = composer3;
                                                    composer3.endReplaceGroup();
                                                } else {
                                                    if (!(illustration2 instanceof Illustration.Url) && illustration2 != null) {
                                                        composer3.startReplaceGroup(-830597935);
                                                        composer3.endReplaceGroup();
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    composer3.startReplaceGroup(-830575563);
                                                    composer3.endReplaceGroup();
                                                }
                                            }
                                            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM());
                                            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer3, 6);
                                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str10);
                                            hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                                            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, weight$default);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!(composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor2);
                                            } else {
                                                composer3.useNode();
                                            }
                                            m5397constructorimpl2 = Updater.m5397constructorimpl(composer3);
                                            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                                            }
                                            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart(composer3, 1146029082, "C:StepChoice.kt#o4hur0");
                                            if ((!list3.isEmpty() ? list3 : null) == null) {
                                                composer3.startReplaceGroup(1146033482);
                                                composer3.endReplaceGroup();
                                                z = true;
                                            } else {
                                                composer3.startReplaceGroup(1146033483);
                                                ComposerKt.sourceInformation(composer3, "*116@4427L700,113@4231L896");
                                                Composer composer4 = composer3;
                                                z = true;
                                                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1699671247, true, new Function3() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda11
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                        Unit StepChoice$lambda$16$lambda$15$lambda$8$lambda$7;
                                                        StepChoice$lambda$16$lambda$15$lambda$8$lambda$7 = StepChoiceKt.StepChoice$lambda$16$lambda$15$lambda$8$lambda$7(list3, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                                        return StepChoice$lambda$16$lambda$15$lambda$8$lambda$7;
                                                    }
                                                }, composer3, 54), composer4, 1573296, 57);
                                                composer3 = composer4;
                                                String str15 = str7;
                                                if (str15 == null || StringsKt.isBlank(str15)) {
                                                    String str16 = str8;
                                                    if (str16 == null || StringsKt.isBlank(str16)) {
                                                        String str17 = str14;
                                                        if (str17 == null || StringsKt.isBlank(str17)) {
                                                            composer3.startReplaceGroup(1336509686);
                                                            composer3.endReplaceGroup();
                                                            Unit unit = Unit.INSTANCE;
                                                            composer3.endReplaceGroup();
                                                            Unit unit2 = Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                                composer3.startReplaceGroup(1341700357);
                                                ComposerKt.sourceInformation(composer3, "135@5252L9");
                                                SpacersKt.Spacer2(composer3, 0);
                                                composer3.endReplaceGroup();
                                                Unit unit3 = Unit.INSTANCE;
                                                composer3.endReplaceGroup();
                                                Unit unit22 = Unit.INSTANCE;
                                            }
                                            String str18 = str7;
                                            str11 = !((str18 != null || StringsKt.isBlank(str18)) ? z : false) ? str7 : null;
                                            if (str11 == null) {
                                                composer3.startReplaceGroup(1147136865);
                                                composer3.endReplaceGroup();
                                            } else {
                                                composer3.startReplaceGroup(1147136866);
                                                ComposerKt.sourceInformation(composer3, "*142@5462L10,143@5520L6,140@5379L184");
                                                Composer composer5 = composer3;
                                                TextKt.m2626Text4IGK_g(str11, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, 6).getH6(), composer5, 0, 0, 65530);
                                                composer3 = composer5;
                                                Unit unit4 = Unit.INSTANCE;
                                                composer3.endReplaceGroup();
                                                Unit unit5 = Unit.INSTANCE;
                                            }
                                            String str19 = str8;
                                            str12 = !((str19 != null || StringsKt.isBlank(str19)) ? z : false) ? str8 : null;
                                            if (str12 == null) {
                                                composer3.startReplaceGroup(1147421972);
                                                composer3.endReplaceGroup();
                                            } else {
                                                composer3.startReplaceGroup(1147421973);
                                                ComposerKt.sourceInformation(composer3, "*150@5755L10,151@5816L6,148@5669L194");
                                                Composer composer6 = composer3;
                                                TextKt.m2626Text4IGK_g(str12, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, 6).getBody2(), composer6, 0, 0, 65530);
                                                composer3 = composer6;
                                                Unit unit6 = Unit.INSTANCE;
                                                composer3.endReplaceGroup();
                                                Unit unit7 = Unit.INSTANCE;
                                            }
                                            String str20 = str14;
                                            str13 = !((str20 != null || StringsKt.isBlank(str20)) ? z : false) ? str14 : null;
                                            if (str13 == null) {
                                                composer3.startReplaceGroup(1147718518);
                                                composer3.endReplaceGroup();
                                            } else {
                                                composer3.startReplaceGroup(1147718519);
                                                ComposerKt.sourceInformation(composer3, "*158@6052L10,159@6115L6,156@5967L193");
                                                Composer composer7 = composer3;
                                                TextKt.m2626Text4IGK_g(str13, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, 6).getFooter1(), composer7, 0, 0, 65530);
                                                composer3 = composer7;
                                                Unit unit8 = Unit.INSTANCE;
                                                composer3.endReplaceGroup();
                                                Unit unit9 = Unit.INSTANCE;
                                            }
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            if (chevron == null) {
                                                composer3.startReplaceGroup(-830503531);
                                                composer3.endReplaceGroup();
                                            } else if (z2) {
                                                composer3.startReplaceGroup(-830502119);
                                                ComposerKt.sourceInformation(composer3, "166@6277L40");
                                                TickerCheckboxKt.TickerCheckbox(((StatusIcon.Checkbox) chevron).getState(), composer3, 0);
                                                composer3.endReplaceGroup();
                                            } else {
                                                if (chevron instanceof StatusIcon.Chevron) {
                                                    composer3.startReplaceGroup(-830499629);
                                                    ComposerKt.sourceInformation(composer3, "167@6355L34");
                                                    Composer composer8 = composer3;
                                                    ChevronKt.m11403ChevronFNF3uiM(null, null, 0L, composer8, 6, 6);
                                                    composer2 = composer8;
                                                    composer2.endReplaceGroup();
                                                } else {
                                                    composer2 = composer3;
                                                    if (!(chevron instanceof StatusIcon.Radio)) {
                                                        composer2.startReplaceGroup(-830504533);
                                                        composer2.endReplaceGroup();
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    composer2.startReplaceGroup(-830497382);
                                                    ComposerKt.sourceInformation(composer2, "168@6425L41");
                                                    TickerRadioKt.TickerRadio(((StatusIcon.Radio) chevron).getChecked(), composer2, 0);
                                                    composer2.endReplaceGroup();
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
                                                Illustration illustration4 = illustration2;
                                                list2 = list3;
                                                illustration3 = illustration4;
                                                str9 = str14;
                                                statusIcon2 = chevron;
                                                function02 = function03;
                                                modifier3 = modifier4;
                                            }
                                            composer2 = composer3;
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            composer2.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            if (ComposerKt.isTraceInProgress()) {
                                            }
                                            Illustration illustration42 = illustration2;
                                            list2 = list3;
                                            illustration3 = illustration42;
                                            str9 = str14;
                                            statusIcon2 = chevron;
                                            function02 = function03;
                                            modifier3 = modifier4;
                                        }
                                        i11 = 6;
                                        Pair pair22 = TuplesKt.to(m6094boximpl, borderStroke);
                                        startRestartGroup.endReplaceGroup();
                                        Modifier border2 = BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i11).getMedium()), ((Color) pair22.component1()).m6114unboximpl(), null, 2, null), (BorderStroke) pair22.component2(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i11).getMedium());
                                        if (function04 == null) {
                                        }
                                        Modifier m1222paddingVpY3zN42 = PaddingKt.m1222paddingVpY3zN4(border2, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_43, centerVertically2, startRestartGroup, 54);
                                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                        CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN42);
                                        Modifier modifier42 = companion;
                                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                        }
                                        startRestartGroup.startReusableNode();
                                        if (startRestartGroup.getInserting()) {
                                        }
                                        m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                                        Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!m5397constructorimpl.getInserting()) {
                                        }
                                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash3);
                                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 21344643, "C107@4007L2177:StepChoice.kt#o4hur0");
                                        if (illustration2 instanceof Illustration.Drawable) {
                                        }
                                        Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_422 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM());
                                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_422, Alignment.INSTANCE.getStart(), composer3, 6);
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str10);
                                        hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                        CompositionLocalMap currentCompositionLocalMap22 = composer3.getCurrentCompositionLocalMap();
                                        Modifier materializeModifier22 = ComposedModifierKt.materializeModifier(composer3, weight$default2);
                                        Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                        }
                                        m5397constructorimpl2 = Updater.m5397constructorimpl(composer3);
                                        Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!m5397constructorimpl2.getInserting()) {
                                        }
                                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash22);
                                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composer3, 1146029082, "C:StepChoice.kt#o4hur0");
                                        if ((!list3.isEmpty() ? list3 : null) == null) {
                                        }
                                        String str182 = str7;
                                        if (!((str182 != null || StringsKt.isBlank(str182)) ? z : false)) {
                                        }
                                        if (str11 == null) {
                                        }
                                        String str192 = str8;
                                        if (!((str192 != null || StringsKt.isBlank(str192)) ? z : false)) {
                                        }
                                        if (str12 == null) {
                                        }
                                        String str202 = str14;
                                        if (!((str202 != null || StringsKt.isBlank(str202)) ? z : false)) {
                                        }
                                        if (str13 == null) {
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        if (chevron == null) {
                                        }
                                        composer2 = composer3;
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        Illustration illustration422 = illustration2;
                                        list2 = list3;
                                        illustration3 = illustration422;
                                        str9 = str14;
                                        statusIcon2 = chevron;
                                        function02 = function03;
                                        modifier3 = modifier42;
                                    }
                                    pair = cardColors;
                                    first = pair.getFirst();
                                    if (first != null) {
                                    }
                                    Color m6094boximpl2 = Color.m6094boximpl(m6114unboximpl);
                                    second = pair.getSecond();
                                    if (!(second instanceof CardBorder.Custom)) {
                                    }
                                    i11 = 6;
                                    Pair pair222 = TuplesKt.to(m6094boximpl2, borderStroke);
                                    startRestartGroup.endReplaceGroup();
                                    Modifier border22 = BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i11).getMedium()), ((Color) pair222.component1()).m6114unboximpl(), null, 2, null), (BorderStroke) pair222.component2(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i11).getMedium());
                                    if (function04 == null) {
                                    }
                                    Modifier m1222paddingVpY3zN422 = PaddingKt.m1222paddingVpY3zN4(border22, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                    Alignment.Vertical centerVertically22 = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_432 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    MeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_432, centerVertically22, startRestartGroup, 54);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap32 = startRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier32 = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN422);
                                    Modifier modifier422 = companion;
                                    Function0<ComposeUiNode> constructor32 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                    }
                                    startRestartGroup.startReusableNode();
                                    if (startRestartGroup.getInserting()) {
                                    }
                                    m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap32, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash32 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!m5397constructorimpl.getInserting()) {
                                    }
                                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash32);
                                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier32, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance222 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 21344643, "C107@4007L2177:StepChoice.kt#o4hur0");
                                    if (illustration2 instanceof Illustration.Drawable) {
                                    }
                                    Modifier weight$default22 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4222 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM());
                                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    MeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4222, Alignment.INSTANCE.getStart(), composer3, 6);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str10);
                                    hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                    CompositionLocalMap currentCompositionLocalMap222 = composer3.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier222 = ComposedModifierKt.materializeModifier(composer3, weight$default22);
                                    Function0<ComposeUiNode> constructor222 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                    }
                                    m5397constructorimpl2 = Updater.m5397constructorimpl(composer3);
                                    Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap222, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash222 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!m5397constructorimpl2.getInserting()) {
                                    }
                                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash222);
                                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier222, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance22 = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 1146029082, "C:StepChoice.kt#o4hur0");
                                    if ((!list3.isEmpty() ? list3 : null) == null) {
                                    }
                                    String str1822 = str7;
                                    if (!((str1822 != null || StringsKt.isBlank(str1822)) ? z : false)) {
                                    }
                                    if (str11 == null) {
                                    }
                                    String str1922 = str8;
                                    if (!((str1922 != null || StringsKt.isBlank(str1922)) ? z : false)) {
                                    }
                                    if (str12 == null) {
                                    }
                                    String str2022 = str14;
                                    if (!((str2022 != null || StringsKt.isBlank(str2022)) ? z : false)) {
                                    }
                                    if (str13 == null) {
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (chevron == null) {
                                    }
                                    composer2 = composer3;
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    Illustration illustration4222 = illustration2;
                                    list2 = list3;
                                    illustration3 = illustration4222;
                                    str9 = str14;
                                    statusIcon2 = chevron;
                                    function02 = function03;
                                    modifier3 = modifier422;
                                }
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup != null) {
                                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda22
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit StepChoice$lambda$17;
                                            StepChoice$lambda$17 = StepChoiceKt.StepChoice$lambda$17(Modifier.this, illustration3, str7, str8, str9, statusIcon2, list2, function02, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                            return StepChoice$lambda$17;
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i10 = i9;
                            if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                            }
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup != null) {
                            }
                        }
                        i3 |= i14;
                        i8 = i2 & 64;
                        if (i8 == 0) {
                        }
                        i9 = i2 & 128;
                        if (i9 == 0) {
                        }
                        i10 = i9;
                        if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    str6 = str3;
                    i7 = i2 & 32;
                    int i142 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    if (i7 == 0) {
                    }
                    i3 |= i142;
                    i8 = i2 & 64;
                    if (i8 == 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 == 0) {
                    }
                    i10 = i9;
                    if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                str5 = str2;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                str6 = str3;
                i7 = i2 & 32;
                int i1422 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                if (i7 == 0) {
                }
                i3 |= i1422;
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                i9 = i2 & 128;
                if (i9 == 0) {
                }
                i10 = i9;
                if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            str4 = str;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            str5 = str2;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            str6 = str3;
            i7 = i2 & 32;
            int i14222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if (i7 == 0) {
            }
            i3 |= i14222;
            i8 = i2 & 64;
            if (i8 == 0) {
            }
            i9 = i2 & 128;
            if (i9 == 0) {
            }
            i10 = i9;
            if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        illustration2 = illustration;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str4 = str;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        str5 = str2;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        str6 = str3;
        i7 = i2 & 32;
        int i142222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if (i7 == 0) {
        }
        i3 |= i142222;
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        i9 = i2 & 128;
        if (i9 == 0) {
        }
        i10 = i9;
        if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoice$lambda$16$lambda$15$lambda$8$lambda$7(List list, FlowRowScope FlowRow, Composer composer, int i) {
        ComposableLambda rememberComposableLambda;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*120@4593L19,118@4501L586:StepChoice.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1699671247, i, -1, "com.moneyfarm.ds.composables.StepChoice.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StepChoice.kt:117)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final Tag tag = (Tag) it.next();
                MfTag mfTag = MfTag.INSTANCE;
                MfTag.Style style = tag.getStyle();
                final IconInterface icon = tag.getIcon();
                if (icon == null) {
                    composer.startReplaceGroup(-172562021);
                    composer.endReplaceGroup();
                    rememberComposableLambda = null;
                } else {
                    composer.startReplaceGroup(-172562020);
                    ComposerKt.sourceInformation(composer, "*122@4705L326");
                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1293850198, true, new Function3() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$4$lambda$3;
                            StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$4$lambda$3 = StepChoiceKt.StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$4$lambda$3(IconInterface.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$4$lambda$3;
                        }
                    }, composer, 54);
                    composer.endReplaceGroup();
                }
                mfTag.WithText(style, null, rememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(2007295447, true, new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$5;
                        StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$5 = StepChoiceKt.StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$5(Tag.this, (Composer) obj, ((Integer) obj2).intValue());
                        return StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                }, composer, 54), composer, 27648, 2);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$5(Tag tag, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@4595L15:StepChoice.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2007295447, i, -1, "com.moneyfarm.ds.composables.StepChoice.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StepChoice.kt:120)");
            }
            TextKt.m2626Text4IGK_g(tag.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChoice$lambda$16$lambda$15$lambda$8$lambda$7$lambda$6$lambda$4$lambda$3(IconInterface iconInterface, BoxScope let, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(let, "$this$let");
        ComposerKt.sourceInformation(composer, "C123@4743L254:StepChoice.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1293850198, i, -1, "com.moneyfarm.ds.composables.StepChoice.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StepChoice.kt:123)");
            }
            UniconKt.m12227UniconfWhpE4E(iconInterface, null, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM()), 0L, false, 0, composer, 432, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-420285764);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)175@6572L140,175@6557L155:StepChoice.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-420285764, i2, -1, "com.moneyfarm.ds.composables.Preview (StepChoice.kt:174)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1504871368, true, new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$20;
                    Preview$lambda$20 = StepChoiceKt.Preview$lambda$20(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$20;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$21;
                    Preview$lambda$21 = StepChoiceKt.Preview$lambda$21(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$20(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C176@6590L116,176@6582L124:StepChoice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1504871368, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (StepChoice.kt:176)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(481369212, true, new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$20$lambda$19;
                    Preview$lambda$20$lambda$19 = StepChoiceKt.Preview$lambda$20$lambda$19(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$20$lambda$19;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$20$lambda$19(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C177@6604L92:StepChoice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(481369212, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (StepChoice.kt:177)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1215088664, "C178@6673L9:StepChoice.kt#o4hur0");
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

    public static final void StepChoiceFullContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1470008512);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullContent)186@6777L327:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1470008512, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullContent (StepChoice.kt:186)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), "StepChoice title", "StepChoice subtitle", "StepChoice caption", null, CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", HugeIcons.INSTANCE.getIcon("coins-01"))), null, startRestartGroup, 28038, 160);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullContent$lambda$22;
                    StepChoiceFullContent$lambda$22 = StepChoiceKt.StepChoiceFullContent$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullContent$lambda$22;
                }
            });
        }
    }

    public static final void StepChoiceFullPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1803251249);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullPreview)201@7251L47:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1803251249, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullPreview (StepChoice.kt:200)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11868getLambda$1664222740$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullPreview$lambda$23;
                    StepChoiceFullPreview$lambda$23 = StepChoiceKt.StepChoiceFullPreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullPreview$lambda$23;
                }
            });
        }
    }

    public static final void StepChoiceFullWithDrawableIconContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1699722403);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithDrawableIconContent)208@7379L317:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1699722403, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithDrawableIconContent (StepChoice.kt:208)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.debug_ic_avatar_placeholder)), "StepChoice title", "StepChoice subtitle", "StepChoice caption", null, CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, 28038, 160);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithDrawableIconContent$lambda$24;
                    StepChoiceFullWithDrawableIconContent$lambda$24 = StepChoiceKt.StepChoiceFullWithDrawableIconContent$lambda$24(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithDrawableIconContent$lambda$24;
                }
            });
        }
    }

    public static final void StepChoiceFullWithDrawableIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1366479666);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithDrawableIconPreview)223@7859L63:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1366479666, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithDrawableIconPreview (StepChoice.kt:222)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11872getLambda$852860593$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithDrawableIconPreview$lambda$25;
                    StepChoiceFullWithDrawableIconPreview$lambda$25 = StepChoiceKt.StepChoiceFullWithDrawableIconPreview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithDrawableIconPreview$lambda$25;
                }
            });
        }
    }

    public static final void StepChoiceFullLongContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-228601564);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullLongContent)230@7991L519:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-228601564, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullLongContent (StepChoice.kt:230)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Illustration.Icon m11298boximpl = Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01")));
            List createListBuilder = CollectionsKt.createListBuilder();
            for (int i2 = 0; i2 < 5; i2++) {
                createListBuilder.add(new Tag(MfTag.Style.Info, "Tag label", null, 4, null));
            }
            Unit unit = Unit.INSTANCE;
            StepChoice(fillMaxWidth$default, m11298boximpl, "StepChoice with very very very very very very very very very long title", "StepChoice with very very very very very very very very long subtitle", "StepChoice with very very very very very very very very very very very very very very very very long caption", null, CollectionsKt.build(createListBuilder), null, startRestartGroup, 28038, 160);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullLongContent$lambda$28;
                    StepChoiceFullLongContent$lambda$28 = StepChoiceKt.StepChoiceFullLongContent$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullLongContent$lambda$28;
                }
            });
        }
    }

    public static final void StepChoiceFullLongPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-561844301);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullLongPreview)245@8661L51:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-561844301, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullLongPreview (StepChoice.kt:244)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$1433469264$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullLongPreview$lambda$29;
                    StepChoiceFullLongPreview$lambda$29 = StepChoiceKt.StepChoiceFullLongPreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullLongPreview$lambda$29;
                }
            });
        }
    }

    public static final void StepChoiceFullWithCheckboxFilledContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-354347627);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithCheckboxFilledContent)252@8795L361:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-354347627, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithCheckboxFilledContent (StepChoice.kt:252)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            StepChoice(fillMaxWidth$default, Illustration.Icon.m11298boximpl(m11299constructorimpl), "StepChoice title", "StepChoice subtitle", "StepChoice caption", new StatusIcon.Checkbox(CheckboxState.Filled), CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, 28038, 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithCheckboxFilledContent$lambda$30;
                    StepChoiceFullWithCheckboxFilledContent$lambda$30 = StepChoiceKt.StepChoiceFullWithCheckboxFilledContent$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithCheckboxFilledContent$lambda$30;
                }
            });
        }
    }

    public static final void StepChoiceFullWithCheckboxFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-687590364);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithCheckboxFilledPreview)268@9321L65:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-687590364, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithCheckboxFilledPreview (StepChoice.kt:267)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$1125166849$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithCheckboxFilledPreview$lambda$31;
                    StepChoiceFullWithCheckboxFilledPreview$lambda$31 = StepChoiceKt.StepChoiceFullWithCheckboxFilledPreview$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithCheckboxFilledPreview$lambda$31;
                }
            });
        }
    }

    public static final void StepChoiceFullWithCheckboxPartialContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1465915044);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithCheckboxPartialContent)275@9470L362:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1465915044, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithCheckboxPartialContent (StepChoice.kt:275)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            StepChoice(fillMaxWidth$default, Illustration.Icon.m11298boximpl(m11299constructorimpl), "StepChoice title", "StepChoice subtitle", "StepChoice caption", new StatusIcon.Checkbox(CheckboxState.Partial), CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, 28038, 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithCheckboxPartialContent$lambda$32;
                    StepChoiceFullWithCheckboxPartialContent$lambda$32 = StepChoiceKt.StepChoiceFullWithCheckboxPartialContent$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithCheckboxPartialContent$lambda$32;
                }
            });
        }
    }

    public static final void StepChoiceFullWithCheckboxPartialPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1799157781);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithCheckboxPartialPreview)291@9998L66:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1799157781, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithCheckboxPartialPreview (StepChoice.kt:290)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11866getLambda$1438259026$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithCheckboxPartialPreview$lambda$33;
                    StepChoiceFullWithCheckboxPartialPreview$lambda$33 = StepChoiceKt.StepChoiceFullWithCheckboxPartialPreview$lambda$33(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithCheckboxPartialPreview$lambda$33;
                }
            });
        }
    }

    public static final void StepChoiceFullWithCheckboxEmptyContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1166303280);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithCheckboxEmptyContent)298@10146L360:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1166303280, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithCheckboxEmptyContent (StepChoice.kt:298)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            StepChoice(fillMaxWidth$default, Illustration.Icon.m11298boximpl(m11299constructorimpl), "StepChoice title", "StepChoice subtitle", "StepChoice caption", new StatusIcon.Checkbox(CheckboxState.Empty), CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, 28038, 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithCheckboxEmptyContent$lambda$34;
                    StepChoiceFullWithCheckboxEmptyContent$lambda$34 = StepChoiceKt.StepChoiceFullWithCheckboxEmptyContent$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithCheckboxEmptyContent$lambda$34;
                }
            });
        }
    }

    public static final void StepChoiceFullWithCheckboxEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1499546017);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithCheckboxEmptyPreview)314@10670L64:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1499546017, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithCheckboxEmptyPreview (StepChoice.kt:313)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11867getLambda$1579617310$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithCheckboxEmptyPreview$lambda$35;
                    StepChoiceFullWithCheckboxEmptyPreview$lambda$35 = StepChoiceKt.StepChoiceFullWithCheckboxEmptyPreview$lambda$35(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithCheckboxEmptyPreview$lambda$35;
                }
            });
        }
    }

    public static final void StepChoiceFullWithRadioCheckedContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1864874574);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithRadioCheckedContent)321@10815L342:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1864874574, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithRadioCheckedContent (StepChoice.kt:321)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            StepChoice(fillMaxWidth$default, Illustration.Icon.m11298boximpl(m11299constructorimpl), "StepChoice title", "StepChoice subtitle", "StepChoice caption", new StatusIcon.Radio(true), CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, 28038, 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithRadioCheckedContent$lambda$36;
                    StepChoiceFullWithRadioCheckedContent$lambda$36 = StepChoiceKt.StepChoiceFullWithRadioCheckedContent$lambda$36(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithRadioCheckedContent$lambda$36;
                }
            });
        }
    }

    public static final void StepChoiceFullWithRadioCheckedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1531631837);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithRadioCheckedPreview)337@11320L63:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1531631837, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithRadioCheckedPreview (StepChoice.kt:336)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11870getLambda$687708422$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithRadioCheckedPreview$lambda$37;
                    StepChoiceFullWithRadioCheckedPreview$lambda$37 = StepChoiceKt.StepChoiceFullWithRadioCheckedPreview$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithRadioCheckedPreview$lambda$37;
                }
            });
        }
    }

    public static final void StepChoiceFullWithRadioEmptyContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(25901096);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithRadioEmptyContent)344@11462L343:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(25901096, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithRadioEmptyContent (StepChoice.kt:344)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"));
            StepChoice(fillMaxWidth$default, Illustration.Icon.m11298boximpl(m11299constructorimpl), "StepChoice title", "StepChoice subtitle", "StepChoice caption", new StatusIcon.Radio(false), CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, 28038, 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithRadioEmptyContent$lambda$38;
                    StepChoiceFullWithRadioEmptyContent$lambda$38 = StepChoiceKt.StepChoiceFullWithRadioEmptyContent$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithRadioEmptyContent$lambda$38;
                }
            });
        }
    }

    public static final void StepChoiceFullWithRadioEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-307341641);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceFullWithRadioEmptyPreview)360@11966L61:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-307341641, i, -1, "com.moneyfarm.ds.composables.StepChoiceFullWithRadioEmptyPreview (StepChoice.kt:359)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11869getLambda$1824733164$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceFullWithRadioEmptyPreview$lambda$39;
                    StepChoiceFullWithRadioEmptyPreview$lambda$39 = StepChoiceKt.StepChoiceFullWithRadioEmptyPreview$lambda$39(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceFullWithRadioEmptyPreview$lambda$39;
                }
            });
        }
    }

    public static final void StepChoiceNoIconContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(895415317);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoIconContent)367@12094L158:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(895415317, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoIconContent (StepChoice.kt:367)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, "StepChoice title", "StepChoice subtitle", "StepChoice caption", null, null, null, startRestartGroup, 28038, 226);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoIconContent$lambda$40;
                    StepChoiceNoIconContent$lambda$40 = StepChoiceKt.StepChoiceNoIconContent$lambda$40(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoIconContent$lambda$40;
                }
            });
        }
    }

    public static final void StepChoiceNoIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(562172580);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoIconPreview)378@12401L49:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(562172580, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoIconPreview (StepChoice.kt:377)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$1024583553$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoIconPreview$lambda$41;
                    StepChoiceNoIconPreview$lambda$41 = StepChoiceKt.StepChoiceNoIconPreview$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoIconPreview$lambda$41;
                }
            });
        }
    }

    public static final void StepChoiceNoChevronContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-552943349);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoChevronContent)385@12520L239:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-552943349, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoChevronContent (StepChoice.kt:385)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), "StepChoice title", "StepChoice subtitle", "StepChoice caption", null, null, null, startRestartGroup, 224646, 192);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoChevronContent$lambda$42;
                    StepChoiceNoChevronContent$lambda$42 = StepChoiceKt.StepChoiceNoChevronContent$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoChevronContent$lambda$42;
                }
            });
        }
    }

    public static final void StepChoiceNoChevronPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-886186086);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoChevronPreview)398@12911L52:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-886186086, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoChevronPreview (StepChoice.kt:397)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$838992285$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoChevronPreview$lambda$43;
                    StepChoiceNoChevronPreview$lambda$43 = StepChoiceKt.StepChoiceNoChevronPreview$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoChevronPreview$lambda$43;
                }
            });
        }
    }

    public static final void StepChoiceNoTitleContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2062673806);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoTitleContent)405@13031L184:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2062673806, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoTitleContent (StepChoice.kt:405)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), null, "StepChoice subtitle", "StepChoice caption", null, null, null, startRestartGroup, 27654, 228);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoTitleContent$lambda$44;
                    StepChoiceNoTitleContent$lambda$44 = StepChoiceKt.StepChoiceNoTitleContent$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoTitleContent$lambda$44;
                }
            });
        }
    }

    public static final void StepChoiceNoTitlePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1729431069);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoTitlePreview)416@13365L50:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1729431069, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoTitlePreview (StepChoice.kt:415)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11865getLambda$1115697952$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoTitlePreview$lambda$45;
                    StepChoiceNoTitlePreview$lambda$45 = StepChoiceKt.StepChoiceNoTitlePreview$lambda$45(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoTitlePreview$lambda$45;
                }
            });
        }
    }

    public static final void StepChoiceNoSubtitleContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1687809622);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoSubtitleContent)423@13486L178:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1687809622, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoSubtitleContent (StepChoice.kt:423)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), "StepChoice title", null, "StepChoice caption", null, null, null, startRestartGroup, 24966, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoSubtitleContent$lambda$46;
                    StepChoiceNoSubtitleContent$lambda$46 = StepChoiceKt.StepChoiceNoSubtitleContent$lambda$46(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoSubtitleContent$lambda$46;
                }
            });
        }
    }

    public static final void StepChoiceNoSubtitlePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1354566885);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoSubtitlePreview)434@13817L53:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1354566885, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoSubtitlePreview (StepChoice.kt:433)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11873getLambda$999478462$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoSubtitlePreview$lambda$47;
                    StepChoiceNoSubtitlePreview$lambda$47 = StepChoiceKt.StepChoiceNoSubtitlePreview$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoSubtitlePreview$lambda$47;
                }
            });
        }
    }

    public static final void StepChoiceNoCaptionContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1208220992);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoCaptionContent)441@13940L180:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1208220992, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoCaptionContent (StepChoice.kt:441)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), "StepChoice title", "StepChoice subtitle", null, null, null, null, startRestartGroup, 3462, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoCaptionContent$lambda$48;
                    StepChoiceNoCaptionContent$lambda$48 = StepChoiceKt.StepChoiceNoCaptionContent$lambda$48(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoCaptionContent$lambda$48;
                }
            });
        }
    }

    public static final void StepChoiceNoCaptionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1541463729);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoCaptionPreview)452@14272L52:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1541463729, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoCaptionPreview (StepChoice.kt:451)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$183714642$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoCaptionPreview$lambda$49;
                    StepChoiceNoCaptionPreview$lambda$49 = StepChoiceKt.StepChoiceNoCaptionPreview$lambda$49(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoCaptionPreview$lambda$49;
                }
            });
        }
    }

    public static final void StepChoiceNoSubtitleNoCaptionContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1977154265);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoSubtitleNoCaptionContent)459@14404L142:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1977154265, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoSubtitleNoCaptionContent (StepChoice.kt:459)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), "StepChoice title", null, null, null, null, null, startRestartGroup, 390, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoSubtitleNoCaptionContent$lambda$50;
                    StepChoiceNoSubtitleNoCaptionContent$lambda$50 = StepChoiceKt.StepChoiceNoSubtitleNoCaptionContent$lambda$50(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoSubtitleNoCaptionContent$lambda$50;
                }
            });
        }
    }

    public static final void StepChoiceNoSubtitleNoCaptionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1643911528);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoSubtitleNoCaptionPreview)469@14708L62:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1643911528, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoSubtitleNoCaptionPreview (StepChoice.kt:468)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$1849414571$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoSubtitleNoCaptionPreview$lambda$51;
                    StepChoiceNoSubtitleNoCaptionPreview$lambda$51 = StepChoiceKt.StepChoiceNoSubtitleNoCaptionPreview$lambda$51(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoSubtitleNoCaptionPreview$lambda$51;
                }
            });
        }
    }

    public static final void StepChoiceNoTitleNoCaptionContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1887035553);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoTitleNoCaptionContent)476@14847L148:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1887035553, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoTitleNoCaptionContent (StepChoice.kt:476)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), null, "StepChoice subtitle", null, null, null, null, startRestartGroup, 3078, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoTitleNoCaptionContent$lambda$52;
                    StepChoiceNoTitleNoCaptionContent$lambda$52 = StepChoiceKt.StepChoiceNoTitleNoCaptionContent$lambda$52(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoTitleNoCaptionContent$lambda$52;
                }
            });
        }
    }

    public static final void StepChoiceNoTitleNoCaptionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1553792816);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoTitleNoCaptionPreview)486@15154L59:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1553792816, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoTitleNoCaptionPreview (StepChoice.kt:485)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.getLambda$2128749517$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoTitleNoCaptionPreview$lambda$53;
                    StepChoiceNoTitleNoCaptionPreview$lambda$53 = StepChoiceKt.StepChoiceNoTitleNoCaptionPreview$lambda$53(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoTitleNoCaptionPreview$lambda$53;
                }
            });
        }
    }

    public static final void StepChoiceNoTitleNoSubtitleContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1143485291);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoTitleNoSubtitleContent)493@15291L146:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1143485291, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoTitleNoSubtitleContent (StepChoice.kt:493)");
            }
            StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("payment-success-01"))), null, null, "StepChoice caption", null, null, null, startRestartGroup, 24582, 236);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoTitleNoSubtitleContent$lambda$54;
                    StepChoiceNoTitleNoSubtitleContent$lambda$54 = StepChoiceKt.StepChoiceNoTitleNoSubtitleContent$lambda$54(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoTitleNoSubtitleContent$lambda$54;
                }
            });
        }
    }

    public static final void StepChoiceNoTitleNoSubtitlePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1476728028);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepChoiceNoTitleNoSubtitlePreview)503@15597L60:StepChoice.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1476728028, i, -1, "com.moneyfarm.ds.composables.StepChoiceNoTitleNoSubtitlePreview (StepChoice.kt:502)");
            }
            Preview(ComposableSingletons$StepChoiceKt.INSTANCE.m11871getLambda$832939481$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StepChoiceKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepChoiceNoTitleNoSubtitlePreview$lambda$55;
                    StepChoiceNoTitleNoSubtitlePreview$lambda$55 = StepChoiceKt.StepChoiceNoTitleNoSubtitlePreview$lambda$55(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepChoiceNoTitleNoSubtitlePreview$lambda$55;
                }
            });
        }
    }
}
