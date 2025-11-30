package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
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
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardListItem;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.ActionCardStyleKt;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.ProfileChunk;
import io.sentry.SentryLogEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ActionCard.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a}\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001as\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0019\u001a%\u0010\u001a\u001a\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001b\u001a!\u0010\u001c\u001a\u00020\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001b\u001a \u0010\u001f\u001a\u00020\u00012\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u00010!¢\u0006\u0002\b\"H\u0003¢\u0006\u0002\u0010#\u001ac\u0010$\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\b\b\u0002\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010%\u001a\r\u0010&\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010(\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010)\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010*\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010+\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010,\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010-\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010.\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u0010/\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00100\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00101\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00102\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00103\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00104\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00105\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'\u001a\r\u00106\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010'¨\u00067"}, d2 = {"ActionCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "interaction", "Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;", "image", "Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "title", "Lcom/moneyfarm/ds/composables/models/ActionCardTitle;", SentryLogEvent.JsonKeys.BODY, "", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "listItems", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem;", "caption", "style", "Lcom/moneyfarm/ds/composables/models/ActionCardStyle;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;Lcom/moneyfarm/ds/composables/models/ActionCardImage;Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Landroidx/compose/runtime/Composer;II)V", "ActionCardContent", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;Lcom/moneyfarm/ds/composables/models/ActionCardImage;Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Image", "data", "(Lcom/moneyfarm/ds/composables/models/ActionCardImage;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Tags", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Title", "(Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ListItems", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ActionCardFullPreview", "(Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;Ljava/util/List;Lcom/moneyfarm/ds/composables/models/ActionCardImage;Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ActionCardImageNonePreview", "(Landroidx/compose/runtime/Composer;I)V", "ActionCardDuoToneLeftPreview", "ActionCardDuoToneRightPreview", "ActionCardDrawableLeftPreview", "ActionCardDrawableLeftNoClipPreview", "ActionCardDrawableRightPreview", "ActionCardDrawableRightNoClipPreview", "ActionCardDuoToneLeftWithCheckboxFilledPreview", "ActionCardDuoToneLeftWithCheckboxPartialPreview", "ActionCardDuoToneLeftWithCheckboxEmptyPreview", "ActionCardDuoToneLeftWithRadioFilledPreview", "ActionCardDuoToneLeftWithRadioEmptyPreview", "ActionCardDuoToneLeftWithChevronPreview", "ActionCardDuoToneLeftWithIconPreview", "ActionCardDuoToneLeftWithCtaPreview", "ActionCardDuoToneLeftWithLinkPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ActionCardKt {

    /* compiled from: ActionCard.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionCardInteraction.Icon.Style.values().length];
            try {
                iArr[ActionCardInteraction.Icon.Style.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCard$lambda$5(Modifier modifier, ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, ActionCardStyle actionCardStyle, int i, int i2, Composer composer, int i3) {
        ActionCard(modifier, actionCardInteraction, actionCardImage, actionCardTitle, str, list, list2, str2, actionCardStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardContent$lambda$13(Modifier modifier, ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, int i, int i2, Composer composer, int i3) {
        ActionCardContent(modifier, actionCardInteraction, actionCardImage, actionCardTitle, str, list, list2, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDrawableLeftNoClipPreview$lambda$51(int i, Composer composer, int i2) {
        ActionCardDrawableLeftNoClipPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDrawableLeftPreview$lambda$50(int i, Composer composer, int i2) {
        ActionCardDrawableLeftPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDrawableRightNoClipPreview$lambda$53(int i, Composer composer, int i2) {
        ActionCardDrawableRightNoClipPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDrawableRightPreview$lambda$52(int i, Composer composer, int i2) {
        ActionCardDrawableRightPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftPreview$lambda$48(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithCheckboxEmptyPreview$lambda$56(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithCheckboxEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithCheckboxFilledPreview$lambda$54(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithCheckboxFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithCheckboxPartialPreview$lambda$55(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithCheckboxPartialPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithChevronPreview$lambda$59(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithChevronPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithCtaPreview$lambda$61(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithIconPreview$lambda$60(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithLinkPreview$lambda$62(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithLinkPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithRadioEmptyPreview$lambda$58(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithRadioEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneLeftWithRadioFilledPreview$lambda$57(int i, Composer composer, int i2) {
        ActionCardDuoToneLeftWithRadioFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardDuoToneRightPreview$lambda$49(int i, Composer composer, int i2) {
        ActionCardDuoToneRightPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardFullPreview$lambda$46(ActionCardInteraction actionCardInteraction, List list, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list2, String str2, int i, int i2, Composer composer, int i3) {
        ActionCardFullPreview(actionCardInteraction, list, actionCardImage, actionCardTitle, str, list2, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardImageNonePreview$lambda$47(int i, Composer composer, int i2) {
        ActionCardImageNonePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Image$lambda$15(ActionCardImage actionCardImage, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Image(actionCardImage, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListItems$lambda$39(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ListItems(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$43(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tags$lambda$23(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Tags(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Title$lambda$27(ActionCardTitle actionCardTitle, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Title(actionCardTitle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ActionCard(Modifier modifier, ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List<Tag> list, List<ActionCardListItem> list2, String str2, ActionCardStyle actionCardStyle, Composer composer, final int i, final int i2) {
        int i3;
        ActionCardInteraction actionCardInteraction2;
        int i4;
        ActionCardImage actionCardImage2;
        int i5;
        ActionCardTitle actionCardTitle2;
        int i6;
        String str3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Modifier modifier2;
        final List<ActionCardListItem> list3;
        final ActionCardStyle actionCardStyle2;
        final ActionCardInteraction actionCardInteraction3;
        final ActionCardImage actionCardImage3;
        final List<Tag> list4;
        final String str4;
        ScopeUpdateScope endRestartGroup;
        String str5;
        List<Tag> list5;
        Composer startRestartGroup = composer.startRestartGroup(-584112441);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCard)N(modifier,interaction,image,title,body,tags,listItems,caption,style):ActionCard.kt#o4hur0");
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i14 = i2 & 2;
        if (i14 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            actionCardInteraction2 = actionCardInteraction;
            i3 |= startRestartGroup.changed(actionCardInteraction2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                actionCardImage2 = actionCardImage;
                i3 |= startRestartGroup.changed(actionCardImage2) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    actionCardTitle2 = actionCardTitle;
                    i3 |= startRestartGroup.changed(actionCardTitle2) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        str3 = str;
                        i3 |= startRestartGroup.changed(str3) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= startRestartGroup.changedInstance(list) ? 131072 : 65536;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= startRestartGroup.changedInstance(list2) ? 1048576 : 524288;
                        }
                        i9 = i2 & 128;
                        if (i9 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i10 = i9;
                            i3 |= startRestartGroup.changed(str2) ? 8388608 : 4194304;
                            i11 = i2 & 256;
                            if (i11 == 0) {
                                i3 |= 100663296;
                            } else if ((i & 100663296) == 0) {
                                i12 = i11;
                                i3 |= startRestartGroup.changed(actionCardStyle) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                                if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                                    Modifier.Companion companion = i13 != 0 ? Modifier.INSTANCE : modifier;
                                    if (i14 != 0) {
                                        actionCardInteraction2 = null;
                                    }
                                    if (i4 != 0) {
                                        actionCardImage2 = null;
                                    }
                                    if (i5 != 0) {
                                        actionCardTitle2 = null;
                                    }
                                    if (i6 != 0) {
                                        str3 = null;
                                    }
                                    List<Tag> emptyList = i7 != 0 ? CollectionsKt.emptyList() : list;
                                    list3 = i8 != 0 ? CollectionsKt.emptyList() : list2;
                                    String str6 = i10 != 0 ? null : str2;
                                    ActionCardStyle.Primary primary = i12 != 0 ? ActionCardStyle.Primary.INSTANCE : actionCardStyle;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-584112441, i3, -1, "com.moneyfarm.ds.composables.ActionCard (ActionCard.kt:52)");
                                    }
                                    boolean z = actionCardInteraction2 instanceof ActionCardInteraction.Chevron;
                                    if (z || (actionCardInteraction2 instanceof ActionCardInteraction.Icon) || (actionCardInteraction2 instanceof ActionCardInteraction.Selection)) {
                                        if (actionCardImage2 instanceof ActionCardImage.Right) {
                                            str5 = "The ActionCardImage.Right is";
                                        } else {
                                            List<ActionCardListItem> list6 = list3;
                                            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                                Iterator<T> it = list6.iterator();
                                                while (it.hasNext()) {
                                                    if (((ActionCardListItem) it.next()).getOnInfoClick() != null) {
                                                        str5 = "Clickable list items are";
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (str5 == null) {
                                            throw new IllegalStateException(str5 + " not compatible with interaction type in [Chevron, Icon, Selection]. Check your code!");
                                        }
                                        if (actionCardInteraction2 == null || (actionCardInteraction2 instanceof ActionCardInteraction.Cta) || (actionCardInteraction2 instanceof ActionCardInteraction.Link) || z || (actionCardInteraction2 instanceof ActionCardInteraction.Icon)) {
                                            List<Tag> list7 = emptyList;
                                            startRestartGroup.startReplaceGroup(1308725231);
                                            ComposerKt.sourceInformation(startRestartGroup, "102@3948L6,103@3997L12,105@4079L6,106@4160L12,107@4223L6,109@4272L14,100@3874L648");
                                            modifier2 = companion;
                                            Modifier ActionCard$setClickable = ActionCard$setClickable(BorderKt.m658borderxT4_qwU(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), ActionCardStyleKt.background(primary, startRestartGroup, (i3 >> 24) & 14), null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), actionCardInteraction2, startRestartGroup, 0);
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, ActionCard$setClickable);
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
                                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -292309566, "C112@4371L141:ActionCard.kt#o4hur0");
                                            ActionCard$Content(actionCardInteraction2, actionCardImage2, actionCardTitle2, str3, list7, list3, str6, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), startRestartGroup, 6);
                                            list5 = list7;
                                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                            startRestartGroup.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                            startRestartGroup.endReplaceGroup();
                                        } else {
                                            if (!(actionCardInteraction2 instanceof ActionCardInteraction.Selection)) {
                                                startRestartGroup.startReplaceGroup(1308719653);
                                                startRestartGroup.endReplaceGroup();
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            startRestartGroup.startReplaceGroup(1916459646);
                                            ComposerKt.sourceInformation(startRestartGroup, "120@4618L14,124@4752L231,119@4570L413");
                                            ActionCardInteraction.Selection selection = (ActionCardInteraction.Selection) actionCardInteraction2;
                                            final List<Tag> list8 = emptyList;
                                            final ActionCardInteraction actionCardInteraction4 = actionCardInteraction2;
                                            final List<ActionCardListItem> list9 = list3;
                                            final ActionCardImage actionCardImage4 = actionCardImage2;
                                            final String str7 = str6;
                                            final ActionCardTitle actionCardTitle3 = actionCardTitle2;
                                            final String str8 = str3;
                                            SelectableCardKt.SelectableCard(selection.getState(), selection.getOnClick(), ActionCard$setClickable(companion, actionCardInteraction2, startRestartGroup, i3 & 14), primary, ComposableLambdaKt.rememberComposableLambda(1607749496, true, new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda6
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    Unit ActionCard$lambda$4;
                                                    ActionCard$lambda$4 = ActionCardKt.ActionCard$lambda$4(ActionCardInteraction.this, actionCardImage4, actionCardTitle3, str8, list8, list9, str7, (Composer) obj, ((Integer) obj2).intValue());
                                                    return ActionCard$lambda$4;
                                                }
                                            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 15) & 7168) | 24576, 0);
                                            startRestartGroup.endReplaceGroup();
                                            list5 = emptyList;
                                            modifier2 = companion;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        actionCardInteraction3 = actionCardInteraction2;
                                        actionCardImage3 = actionCardImage2;
                                        str4 = str6;
                                        actionCardStyle2 = primary;
                                        list4 = list5;
                                    }
                                    str5 = null;
                                    if (str5 == null) {
                                    }
                                } else {
                                    startRestartGroup.skipToGroupEnd();
                                    modifier2 = modifier;
                                    list3 = list2;
                                    actionCardStyle2 = actionCardStyle;
                                    actionCardInteraction3 = actionCardInteraction2;
                                    actionCardImage3 = actionCardImage2;
                                    list4 = list;
                                    str4 = str2;
                                }
                                final ActionCardTitle actionCardTitle4 = actionCardTitle2;
                                final String str9 = str3;
                                endRestartGroup = startRestartGroup.endRestartGroup();
                                if (endRestartGroup != null) {
                                    final Modifier modifier3 = modifier2;
                                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit ActionCard$lambda$5;
                                            ActionCard$lambda$5 = ActionCardKt.ActionCard$lambda$5(Modifier.this, actionCardInteraction3, actionCardImage3, actionCardTitle4, str9, list4, list3, str4, actionCardStyle2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                            return ActionCard$lambda$5;
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i12 = i11;
                            if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                            }
                            final ActionCardTitle actionCardTitle42 = actionCardTitle2;
                            final String str92 = str3;
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup != null) {
                            }
                        }
                        i10 = i9;
                        i11 = i2 & 256;
                        if (i11 == 0) {
                        }
                        i12 = i11;
                        if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                        }
                        final ActionCardTitle actionCardTitle422 = actionCardTitle2;
                        final String str922 = str3;
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    str3 = str;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 != 0) {
                    }
                    i10 = i9;
                    i11 = i2 & 256;
                    if (i11 == 0) {
                    }
                    i12 = i11;
                    if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                    }
                    final ActionCardTitle actionCardTitle4222 = actionCardTitle2;
                    final String str9222 = str3;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                actionCardTitle2 = actionCardTitle;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                str3 = str;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                }
                i10 = i9;
                i11 = i2 & 256;
                if (i11 == 0) {
                }
                i12 = i11;
                if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                }
                final ActionCardTitle actionCardTitle42222 = actionCardTitle2;
                final String str92222 = str3;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            actionCardImage2 = actionCardImage;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            actionCardTitle2 = actionCardTitle;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            str3 = str;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            i9 = i2 & 128;
            if (i9 != 0) {
            }
            i10 = i9;
            i11 = i2 & 256;
            if (i11 == 0) {
            }
            i12 = i11;
            if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
            }
            final ActionCardTitle actionCardTitle422222 = actionCardTitle2;
            final String str922222 = str3;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        actionCardInteraction2 = actionCardInteraction;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        actionCardImage2 = actionCardImage;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        actionCardTitle2 = actionCardTitle;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        str3 = str;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        i9 = i2 & 128;
        if (i9 != 0) {
        }
        i10 = i9;
        i11 = i2 & 256;
        if (i11 == 0) {
        }
        i12 = i11;
        if (startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
        }
        final ActionCardTitle actionCardTitle4222222 = actionCardTitle2;
        final String str9222222 = str3;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final Modifier ActionCard$setClickable(Modifier modifier, ActionCardInteraction actionCardInteraction, Composer composer, int i) {
        Modifier modifier2;
        ComposerKt.sourceInformationMarkerStart(composer, 384517749, "C(setClickable):ActionCard.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(384517749, i, -1, "com.moneyfarm.ds.composables.ActionCard.setClickable (ActionCard.kt:68)");
        }
        if (actionCardInteraction == null || (actionCardInteraction instanceof ActionCardInteraction.Cta) || (actionCardInteraction instanceof ActionCardInteraction.Link)) {
            modifier2 = modifier;
        } else if (actionCardInteraction instanceof ActionCardInteraction.Chevron) {
            modifier2 = ClickableKt.m687clickableoSLSa3U$default(modifier, false, null, null, null, ((ActionCardInteraction.Chevron) actionCardInteraction).getOnClick(), 15, null);
        } else if (actionCardInteraction instanceof ActionCardInteraction.Icon) {
            modifier2 = ClickableKt.m687clickableoSLSa3U$default(modifier, false, null, null, null, ((ActionCardInteraction.Icon) actionCardInteraction).getOnClick(), 15, null);
        } else {
            if (!(actionCardInteraction instanceof ActionCardInteraction.Selection)) {
                throw new NoWhenBranchMatchedException();
            }
            modifier2 = ClickableKt.m687clickableoSLSa3U$default(modifier, false, null, null, null, ((ActionCardInteraction.Selection) actionCardInteraction).getOnClick(), 15, null);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return modifier2;
    }

    private static final void ActionCard$Content(ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List<Tag> list, List<ActionCardListItem> list2, String str2, Modifier modifier, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 539117373, "C(Content)N(modifier)80@3257L410:ActionCard.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(539117373, i, -1, "com.moneyfarm.ds.composables.ActionCard.Content (ActionCard.kt:79)");
        }
        if (actionCardInteraction instanceof ActionCardInteraction.Selection) {
            actionCardInteraction = null;
        }
        ActionCardContent(modifier, actionCardInteraction, actionCardImage, actionCardTitle, str, list, list2, str2, composer, i & 14, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCard$lambda$4(ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@4766L207:ActionCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1607749496, i, -1, "com.moneyfarm.ds.composables.ActionCard.<anonymous> (ActionCard.kt:125)");
            }
            ActionCard$Content(actionCardInteraction, actionCardImage, actionCardTitle, str, list, list2, str2, PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ActionCardContent(Modifier modifier, ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List<Tag> list, List<ActionCardListItem> list2, String str2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        ActionCardInteraction actionCardInteraction2;
        int i4;
        ActionCardImage actionCardImage2;
        int i5;
        ActionCardTitle actionCardTitle2;
        int i6;
        int i7;
        List<Tag> list3;
        int i8;
        int i9;
        int i10;
        final String str3;
        final String str4;
        final List<Tag> list4;
        Modifier modifier3;
        final ActionCardInteraction actionCardInteraction3;
        final ActionCardImage actionCardImage3;
        final ActionCardTitle actionCardTitle3;
        final List<ActionCardListItem> list5;
        ScopeUpdateScope endRestartGroup;
        List<ActionCardListItem> list6;
        String str5;
        int i11;
        int i12;
        int i13;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1195833271);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardContent)N(modifier,interaction,image,title,body,tags,listItems,caption)146@5335L3033:ActionCard.kt#o4hur0");
        int i14 = i2 & 1;
        if (i14 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i15 = i2 & 2;
        if (i15 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            actionCardInteraction2 = actionCardInteraction;
            i3 |= startRestartGroup.changed(actionCardInteraction2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                actionCardImage2 = actionCardImage;
                i3 |= startRestartGroup.changed(actionCardImage2) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    actionCardTitle2 = actionCardTitle;
                    i3 |= startRestartGroup.changed(actionCardTitle2) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= startRestartGroup.changed(str) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            list3 = list;
                        } else {
                            list3 = list;
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i3 |= startRestartGroup.changedInstance(list3) ? 131072 : 65536;
                            }
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= startRestartGroup.changedInstance(list2) ? 1048576 : 524288;
                        }
                        i9 = i2 & 128;
                        if (i9 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i10 = i9;
                            i3 |= startRestartGroup.changed(str2) ? 8388608 : 4194304;
                            if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                                startRestartGroup.skipToGroupEnd();
                                str3 = str;
                                str4 = str2;
                                list4 = list3;
                                modifier3 = modifier2;
                                actionCardInteraction3 = actionCardInteraction2;
                                actionCardImage3 = actionCardImage2;
                                actionCardTitle3 = actionCardTitle2;
                                list5 = list2;
                            } else {
                                Modifier.Companion companion = i14 != 0 ? Modifier.INSTANCE : modifier2;
                                if (i15 != 0) {
                                    actionCardInteraction2 = null;
                                }
                                ActionCardImage actionCardImage4 = i4 != 0 ? null : actionCardImage2;
                                ActionCardTitle actionCardTitle4 = i5 != 0 ? null : actionCardTitle2;
                                String str6 = i6 != 0 ? null : str;
                                if (i7 != 0) {
                                    list3 = CollectionsKt.emptyList();
                                }
                                List<ActionCardListItem> emptyList = i8 != 0 ? CollectionsKt.emptyList() : list2;
                                String str7 = i10 != 0 ? null : str2;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1195833271, i3, -1, "com.moneyfarm.ds.composables.ActionCardContent (ActionCard.kt:145)");
                                }
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                                modifier3 = companion;
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int i16 = i3;
                                String str8 = str6;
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
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1530862566, "C155@5600L1988:ActionCard.kt#o4hur0");
                                if (!(actionCardImage4 instanceof ActionCardImage.Left)) {
                                    startRestartGroup.startReplaceGroup(1525305319);
                                } else {
                                    startRestartGroup.startReplaceGroup(1530810268);
                                    ComposerKt.sourceInformation(startRestartGroup, "152@5561L19");
                                    Image(actionCardImage4, null, startRestartGroup, 0, 2);
                                }
                                startRestartGroup.endReplaceGroup();
                                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -369235443, "C159@5749L99,164@5862L664,183@6540L109:ActionCard.kt#o4hur0");
                                Tags(list3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), startRestartGroup, ((i16 >> 15) & 14) | 48, 0);
                                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_43, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                startRestartGroup.startReusableNode();
                                if (startRestartGroup.getInserting()) {
                                    startRestartGroup.createNode(constructor3);
                                } else {
                                    startRestartGroup.useNode();
                                }
                                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
                                Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                                }
                                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 107667293, "C168@6033L113:ActionCard.kt#o4hur0");
                                Title(actionCardTitle4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), startRestartGroup, ((i16 >> 9) & 14) | 48, 0);
                                String str9 = str8;
                                if (str9 == null || StringsKt.isBlank(str9)) {
                                    list6 = emptyList;
                                    str5 = null;
                                } else {
                                    list6 = emptyList;
                                    str5 = str8;
                                }
                                if (str5 == null) {
                                    startRestartGroup.startReplaceGroup(107831622);
                                    startRestartGroup.endReplaceGroup();
                                    composer2 = startRestartGroup;
                                    i12 = 0;
                                    i13 = 1;
                                    i11 = 6;
                                } else {
                                    startRestartGroup.startReplaceGroup(107831623);
                                    ComposerKt.sourceInformation(startRestartGroup, "*177@6378L10,178@6443L6,174@6230L264");
                                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    TextStyle body2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody2();
                                    long m12679getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getParagraph().m12679getRegular0d7_KjU();
                                    i11 = 6;
                                    i12 = 0;
                                    i13 = 1;
                                    TextKt.m2626Text4IGK_g(str5, fillMaxWidth$default2, m12679getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, startRestartGroup, 48, 0, 65528);
                                    composer2 = startRestartGroup;
                                    Unit unit = Unit.INSTANCE;
                                    composer2.endReplaceGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ListItems(list6, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i13, null), composer2, ((i16 >> 18) & 14) | 48, i12);
                                String str10 = str7;
                                String str11 = (str10 == null || StringsKt.isBlank(str10)) ? null : str7;
                                if (str11 == null) {
                                    composer2.startReplaceGroup(-368334244);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-368334243);
                                    ComposerKt.sourceInformation(composer2, "*192@6864L10,193@6927L6,189@6728L240");
                                    Composer composer3 = composer2;
                                    TextKt.m2626Text4IGK_g(str11, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i13, null), MoneyfarmTheme.INSTANCE.getColors(composer2, i11).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, i11).getFooter1(), composer3, 48, 0, 65528);
                                    composer2 = composer3;
                                    Unit unit3 = Unit.INSTANCE;
                                    composer2.endReplaceGroup();
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                if (actionCardInteraction2 instanceof ActionCardInteraction.Cta) {
                                    composer2.startReplaceGroup(-1258796287);
                                    ComposerKt.sourceInformation(composer2, "198@7065L240");
                                    ActionCardInteraction.Cta cta = (ActionCardInteraction.Cta) actionCardInteraction2;
                                    Composer composer4 = composer2;
                                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(cta.getLabel(), null, ButtonSimpleStyle.Primary.INSTANCE, ButtonSimpleSize.Small.INSTANCE, null, null, false, false, cta.getOnClick(), composer4, 3456, 242);
                                    composer2 = composer4;
                                    composer2.endReplaceGroup();
                                } else if (actionCardInteraction2 instanceof ActionCardInteraction.Link) {
                                    composer2.startReplaceGroup(-1258787037);
                                    ComposerKt.sourceInformation(composer2, "205@7356L178");
                                    ActionCardInteraction.Link link = (ActionCardInteraction.Link) actionCardInteraction2;
                                    Composer composer5 = composer2;
                                    LinkSimpleKt.m12065LinkSimple64BRcE(link.getLabel(), null, 0, null, null, LinkSimpleStyle.Normal.INSTANCE, null, false, link.getOnClick(), composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 222);
                                    composer2 = composer5;
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1258780683);
                                    composer2.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                if (!(actionCardImage4 instanceof ActionCardImage.Right)) {
                                    composer2.startReplaceGroup(1525305319);
                                } else {
                                    composer2.startReplaceGroup(1532880572);
                                    ComposerKt.sourceInformation(composer2, "216@7648L19");
                                    Image(actionCardImage4, null, composer2, i12, 2);
                                }
                                composer2.endReplaceGroup();
                                if (actionCardInteraction2 instanceof ActionCardInteraction.Chevron) {
                                    composer2.startReplaceGroup(1850566973);
                                    ComposerKt.sourceInformation(composer2, "220@7756L34");
                                    ChevronKt.m11403ChevronFNF3uiM(null, null, 0L, composer2, 6, 6);
                                    composer2.endReplaceGroup();
                                    startRestartGroup = composer2;
                                } else if (actionCardInteraction2 instanceof ActionCardInteraction.Icon) {
                                    composer2.startReplaceGroup(1850569865);
                                    ComposerKt.sourceInformation(composer2, "222@7837L334");
                                    ActionCardInteraction.Icon icon = (ActionCardInteraction.Icon) actionCardInteraction2;
                                    IconInterface icon2 = icon.getIcon();
                                    Modifier autoRtl = AccessibilityUtilsKt.autoRtl(Modifier.INSTANCE);
                                    if (WhenMappings.$EnumSwitchMapping$0[icon.getStyle().ordinal()] != i13) {
                                        Composer composer6 = composer2;
                                        composer6.startReplaceGroup(1850574873);
                                        composer6.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    composer2.startReplaceGroup(1850578978);
                                    ComposerKt.sourceInformation(composer2, "227@8105L6");
                                    long m12359getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, i11).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU();
                                    composer2.endReplaceGroup();
                                    Composer composer7 = composer2;
                                    UniconKt.m12227UniconfWhpE4E(icon2, null, autoRtl, m12359getRegular0d7_KjU, false, 0, composer7, 432, 48);
                                    startRestartGroup = composer7;
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    startRestartGroup = composer2;
                                    if (actionCardInteraction2 instanceof ActionCardInteraction.Selection) {
                                        startRestartGroup.startReplaceGroup(1850581986);
                                        startRestartGroup.endReplaceGroup();
                                        throw new IllegalStateException("The Selection interaction is not allowed at this level. Check your code!");
                                    }
                                    startRestartGroup.startReplaceGroup(1850585887);
                                    startRestartGroup.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                startRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                ActionCardTitle actionCardTitle5 = actionCardTitle4;
                                list4 = list3;
                                actionCardImage3 = actionCardImage4;
                                actionCardTitle3 = actionCardTitle5;
                                actionCardInteraction3 = actionCardInteraction2;
                                str4 = str7;
                                str3 = str8;
                                list5 = list6;
                            }
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup == null) {
                                final Modifier modifier4 = modifier3;
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit ActionCardContent$lambda$13;
                                        ActionCardContent$lambda$13 = ActionCardKt.ActionCardContent$lambda$13(Modifier.this, actionCardInteraction3, actionCardImage3, actionCardTitle3, str3, list4, list5, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return ActionCardContent$lambda$13;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i10 = i9;
                        if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 != 0) {
                    }
                    i10 = i9;
                    if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                actionCardTitle2 = actionCardTitle;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                }
                i10 = i9;
                if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            actionCardImage2 = actionCardImage;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            actionCardTitle2 = actionCardTitle;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            i9 = i2 & 128;
            if (i9 != 0) {
            }
            i10 = i9;
            if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        actionCardInteraction2 = actionCardInteraction;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        actionCardImage2 = actionCardImage;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        actionCardTitle2 = actionCardTitle;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        i9 = i2 & 128;
        if (i9 != 0) {
        }
        i10 = i9;
        if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Image(final ActionCardImage actionCardImage, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1634300681);
        ComposerKt.sourceInformation(startRestartGroup, "C(Image)N(data,modifier):ActionCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(actionCardImage) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1634300681, i3, -1, "com.moneyfarm.ds.composables.Image (ActionCard.kt:239)");
                }
                Illustration illustration = actionCardImage.getIllustration();
                if (illustration instanceof Illustration.Drawable) {
                    startRestartGroup.startReplaceGroup(297856921);
                    ComposerKt.sourceInformation(startRestartGroup, "244@8672L33,241@8544L210");
                    ImageKt.Image(PainterResources_androidKt.painterResource(((Illustration.Drawable) illustration).m11297unboximpl(), startRestartGroup, 0), (String) null, SizeKt.m1273size3ABfNKs(modifier4, Dimens.IconSize.INSTANCE.m12330getActionCardDrawableIconSizeD9Ej5fM()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 48, MenuKt.InTransitionDuration);
                    startRestartGroup.endReplaceGroup();
                    modifier3 = modifier4;
                } else if (illustration instanceof Illustration.Icon) {
                    startRestartGroup.startReplaceGroup(298103867);
                    ComposerKt.sourceInformation(startRestartGroup, "253@9027L6,254@9108L6,248@8788L368");
                    UniconKt.m12228UniconWithRoundBGlqbfp2Q(((Illustration.Icon) illustration).m11304unboximpl(), null, SizeKt.m1273size3ABfNKs(modifier4, Dimens.IconSize.INSTANCE.m12331getActionCardDuoToneIconSizeD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 208);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.endReplaceGroup();
                    modifier3 = modifier4;
                } else {
                    modifier3 = modifier4;
                    if (!(illustration instanceof Illustration.Url)) {
                        startRestartGroup.startReplaceGroup(1395079751);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(298497784);
                    ComposerKt.sourceInformation(startRestartGroup, "257@9189L243");
                    String m11311unboximpl = ((Illustration.Url) illustration).m11311unboximpl();
                    Shape shape = actionCardImage.getShape();
                    if (!actionCardImage.getClipToShape()) {
                        shape = null;
                    }
                    RemoteImageKt.RemoteImage(m11311unboximpl, shape, SizeKt.m1273size3ABfNKs(modifier3, Dimens.IconSize.INSTANCE.m12330getActionCardDrawableIconSizeD9Ej5fM()), actionCardImage.getPlaceholder(), startRestartGroup, 0, 0);
                    startRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Image$lambda$15;
                        Image$lambda$15 = ActionCardKt.Image$lambda$15(ActionCardImage.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Image$lambda$15;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final void Tags(final List<Tag> list, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1279048316);
        ComposerKt.sourceInformation(startRestartGroup, "C(Tags)N(data,modifier):ActionCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1279048316, i3, -1, "com.moneyfarm.ds.composables.Tags (ActionCard.kt:267)");
            }
            if ((!list.isEmpty() ? list : null) == null) {
                startRestartGroup.startReplaceGroup(-821328376);
            } else {
                startRestartGroup.startReplaceGroup(-821328375);
                ComposerKt.sourceInformation(startRestartGroup, "*273@9777L572,269@9572L777");
                FlowLayoutKt.FlowRow(modifier2, Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), null, 0, 0, ComposableLambdaKt.rememberComposableLambda(516998214, true, new Function3() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit Tags$lambda$22$lambda$21;
                        Tags$lambda$22$lambda$21 = ActionCardKt.Tags$lambda$22$lambda$21(list, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return Tags$lambda$22$lambda$21;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 3) & 14) | 1573296, 56);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Tags$lambda$23;
                    Tags$lambda$23 = ActionCardKt.Tags$lambda$23(list, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Tags$lambda$23;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tags$lambda$22$lambda$21(List list, FlowRowScope FlowRow, Composer composer, int i) {
        ComposableLambda rememberComposableLambda;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*277@9911L19,275@9835L490:ActionCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(516998214, i, -1, "com.moneyfarm.ds.composables.Tags.<anonymous>.<anonymous> (ActionCard.kt:274)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final Tag tag = (Tag) it.next();
                MfTag mfTag = MfTag.INSTANCE;
                MfTag.Style style = tag.getStyle();
                final IconInterface icon = tag.getIcon();
                if (icon == null) {
                    composer.startReplaceGroup(1390547852);
                    composer.endReplaceGroup();
                    rememberComposableLambda = null;
                } else {
                    composer.startReplaceGroup(1390547853);
                    ComposerKt.sourceInformation(composer, "*279@10007L278");
                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1594687039, true, new Function3() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Tags$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17;
                            Tags$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17 = ActionCardKt.Tags$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17(IconInterface.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Tags$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17;
                        }
                    }, composer, 54);
                    composer.endReplaceGroup();
                }
                mfTag.WithText(style, null, rememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-1848521120, true, new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Tags$lambda$22$lambda$21$lambda$20$lambda$19;
                        Tags$lambda$22$lambda$21$lambda$20$lambda$19 = ActionCardKt.Tags$lambda$22$lambda$21$lambda$20$lambda$19(Tag.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Tags$lambda$22$lambda$21$lambda$20$lambda$19;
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
    public static final Unit Tags$lambda$22$lambda$21$lambda$20$lambda$19(Tag tag, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C277@9913L15:ActionCard.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1848521120, i, -1, "com.moneyfarm.ds.composables.Tags.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActionCard.kt:277)");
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
    public static final Unit Tags$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17(IconInterface iconInterface, BoxScope let, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(let, "$this$let");
        ComposerKt.sourceInformation(composer, "C280@10037L222:ActionCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1594687039, i, -1, "com.moneyfarm.ds.composables.Tags.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActionCard.kt:280)");
            }
            UniconKt.m12227UniconfWhpE4E(iconInterface, null, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM()), 0L, false, 0, composer, 432, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Title(final ActionCardTitle actionCardTitle, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Triple triple;
        Modifier modifier4;
        Composer startRestartGroup = composer.startRestartGroup(754646641);
        ComposerKt.sourceInformation(startRestartGroup, "C(Title)N(data,modifier):ActionCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(actionCardTitle) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(754646641, i3, -1, "com.moneyfarm.ds.composables.Title (ActionCard.kt:294)");
                }
                if (actionCardTitle instanceof ActionCardTitle.Medium) {
                    startRestartGroup.startReplaceGroup(-634046408);
                    ComposerKt.sourceInformation(startRestartGroup, "296@10535L10");
                    ActionCardTitle.Medium medium = (ActionCardTitle.Medium) actionCardTitle;
                    triple = new Triple(medium.getTitle(), MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getH6(), Boolean.valueOf(medium.getSensitiveContent()));
                    startRestartGroup.endReplaceGroup();
                } else if (actionCardTitle instanceof ActionCardTitle.Large) {
                    startRestartGroup.startReplaceGroup(-634042952);
                    ComposerKt.sourceInformation(startRestartGroup, "297@10643L10");
                    ActionCardTitle.Large large = (ActionCardTitle.Large) actionCardTitle;
                    triple = new Triple(large.getTitle(), MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getH5(), Boolean.valueOf(large.getSensitiveContent()));
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (actionCardTitle != null) {
                        startRestartGroup.startReplaceGroup(-634047854);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(1819590188);
                    startRestartGroup.endReplaceGroup();
                    triple = null;
                }
                if (triple == null || StringsKt.isBlank((CharSequence) triple.getFirst())) {
                    triple = null;
                }
                if (triple == null) {
                    startRestartGroup.startReplaceGroup(1819648499);
                    startRestartGroup.endReplaceGroup();
                    modifier3 = companion;
                } else {
                    startRestartGroup.startReplaceGroup(1819648500);
                    ComposerKt.sourceInformation(startRestartGroup, "*310@11084L6,300@10794L325");
                    String str = (String) triple.component1();
                    TextStyle textStyle = (TextStyle) triple.component2();
                    boolean booleanValue = ((Boolean) triple.component3()).booleanValue();
                    startRestartGroup.startReplaceGroup(-634035725);
                    ComposerKt.sourceInformation(startRestartGroup, "");
                    if (booleanValue) {
                        startRestartGroup.startReplaceGroup(2099867328);
                        ComposerKt.sourceInformation(startRestartGroup, "303@10901L13");
                        Modifier m12114privateModehXAe_Q4 = PrivateModeKt.m12114privateModehXAe_Q4(companion, null, startRestartGroup, 0, 1);
                        startRestartGroup.endReplaceGroup();
                        modifier4 = m12114privateModehXAe_Q4;
                    } else {
                        startRestartGroup.startReplaceGroup(2099928398);
                        startRestartGroup.endReplaceGroup();
                        modifier4 = companion;
                    }
                    startRestartGroup.endReplaceGroup();
                    modifier3 = companion;
                    TextKt.m2626Text4IGK_g(str, modifier4, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, startRestartGroup, 0, 0, 65528);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Title$lambda$27;
                        Title$lambda$27 = ActionCardKt.Title$lambda$27(ActionCardTitle.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Title$lambda$27;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void ListItems(final List<ActionCardListItem> list, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier3;
        String str;
        String str2;
        String str3;
        int i4;
        Modifier modifier4;
        Iterator it;
        int i5;
        boolean z;
        Composer startRestartGroup = composer.startRestartGroup(-1643026737);
        ComposerKt.sourceInformation(startRestartGroup, "C(ListItems)N(data,modifier):ActionCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            ?? r14 = 0;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier modifier5 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1643026737, i3, -1, "com.moneyfarm.ds.composables.ListItems (ActionCard.kt:316)");
                }
                if ((!list.isEmpty() ? list : null) == null) {
                    startRestartGroup.startReplaceGroup(-1962000401);
                    startRestartGroup.endReplaceGroup();
                    modifier3 = modifier5;
                } else {
                    startRestartGroup.startReplaceGroup(-1962000400);
                    ComposerKt.sourceInformation(startRestartGroup, "*318@11279L2607");
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    int i7 = 6;
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                    int i8 = -1159599143;
                    String str4 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier5);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    String str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                    String str6 = "C:ActionCard.kt#o4hur0";
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 47882965, "C:ActionCard.kt#o4hur0");
                    startRestartGroup.startReplaceGroup(-1799570551);
                    ComposerKt.sourceInformation(startRestartGroup, "*325@11549L6,323@11459L2403");
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ActionCardListItem actionCardListItem = (ActionCardListItem) it2.next();
                        Modifier clip = ClipKt.clip(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, i7).getSmall());
                        if (actionCardListItem.getOnInfoClick() != null) {
                            clip = ClickableKt.m687clickableoSLSa3U$default(clip, false, null, null, null, actionCardListItem.getOnInfoClick(), 15, null);
                        }
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_42, centerVertically, startRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, i8, str4);
                        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, r14));
                        CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, clip);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str5);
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
                        Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2046336476, "C330@11869L1325,360@13312L10,361@13377L6,358@13216L212:ActionCard.kt#o4hur0");
                        Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(24));
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, r14);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str4);
                        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, r14));
                        CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m1273size3ABfNKs);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str5);
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor3);
                        } else {
                            startRestartGroup.useNode();
                        }
                        Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                            m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                            m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                        }
                        Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -391793100, str6);
                        ActionCardListItem.Style style = actionCardListItem.getStyle();
                        if (style instanceof ActionCardListItem.Style.Bullet) {
                            startRestartGroup.startReplaceGroup(-391599847);
                            ComposerKt.sourceInformation(startRestartGroup, "338@12267L11,*339@12342L121,339@12314L149");
                            final Pair<Dp, Color> ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$dotParams = ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$dotParams(startRestartGroup, r14);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 389959015, "CC(remember):ActionCard.kt#9igjgp");
                            boolean changed = startRestartGroup.changed(ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$dotParams);
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$lambda$32$lambda$31$lambda$30;
                                        ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$lambda$32$lambda$31$lambda$30 = ActionCardKt.ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$lambda$32$lambda$31$lambda$30(Pair.this, (DrawScope) obj);
                                        return ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$lambda$32$lambda$31$lambda$30;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            CanvasKt.Canvas(companion, (Function1) rememberedValue, startRestartGroup, 6);
                            Unit unit = Unit.INSTANCE;
                            startRestartGroup.endReplaceGroup();
                            it = it2;
                            str = str4;
                            str2 = str6;
                            str3 = str5;
                            z = r14;
                            modifier4 = modifier5;
                            i5 = 6;
                            i4 = -1159599143;
                        } else if (style instanceof ActionCardListItem.Style.Check) {
                            startRestartGroup.startReplaceGroup(-1952285347);
                            ComposerKt.sourceInformation(startRestartGroup, "347@12738L6,344@12560L251");
                            str3 = str5;
                            str = str4;
                            str2 = str6;
                            i4 = -1159599143;
                            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("tick-02"), null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 52);
                            startRestartGroup.endReplaceGroup();
                            it = it2;
                            i5 = 6;
                            modifier4 = modifier5;
                            z = false;
                        } else {
                            str = str4;
                            str2 = str6;
                            str3 = str5;
                            i4 = -1159599143;
                            if (!(style instanceof ActionCardListItem.Style.Number)) {
                                startRestartGroup.startReplaceGroup(-1952296890);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-390986667);
                            ComposerKt.sourceInformation(startRestartGroup, "352@13009L10,353@13083L6,350@12879L267");
                            Composer composer2 = startRestartGroup;
                            modifier4 = modifier5;
                            it = it2;
                            i5 = 6;
                            z = false;
                            TextKt.m2626Text4IGK_g(String.valueOf(((ActionCardListItem.Style.Number) actionCardListItem.getStyle()).getNumber()), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getPrimary().m12360getStrong0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2(), composer2, 0, 0, 65530);
                            startRestartGroup = composer2;
                            startRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        Composer composer3 = startRestartGroup;
                        TextKt.m2626Text4IGK_g(actionCardListItem.getLabel(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i5).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, i5).getBody2(), composer3, 0, 0, 65530);
                        startRestartGroup = composer3;
                        if (actionCardListItem.getOnInfoClick() == null) {
                            startRestartGroup.startReplaceGroup(-2044799839);
                            startRestartGroup.endReplaceGroup();
                        } else {
                            startRestartGroup.startReplaceGroup(-2044799838);
                            ComposerKt.sourceInformation(startRestartGroup, "*369@13763L6,365@13498L324");
                            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i5).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, 432, 48);
                            Unit unit2 = Unit.INSTANCE;
                            startRestartGroup.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        i7 = i5;
                        str6 = str2;
                        str5 = str3;
                        str4 = str;
                        i8 = i4;
                        r14 = z;
                        modifier5 = modifier4;
                        it2 = it;
                    }
                    modifier3 = modifier5;
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Unit unit4 = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ListItems$lambda$39;
                        ListItems$lambda$39 = ActionCardKt.ListItems$lambda$39(list, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ListItems$lambda$39;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        ?? r142 = 0;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final Pair<Dp, Color> ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$dotParams(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1834690901, "C(dotParams)335@12116L6:ActionCard.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1834690901, i, -1, "com.moneyfarm.ds.composables.ListItems.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.dotParams (ActionCard.kt:335)");
        }
        Pair<Dp, Color> pair = TuplesKt.to(Dp.m8846boximpl(Dp.m8848constructorimpl(3)), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12587getRegular0d7_KjU()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return pair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListItems$lambda$38$lambda$37$lambda$36$lambda$35$lambda$33$lambda$32$lambda$31$lambda$30(Pair pair, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, ((Color) pair.getSecond()).m6114unboximpl(), Canvas.mo808toPx0680j_4(((Dp) pair.getFirst()).m8862unboximpl()), 0L, 0.0f, null, null, 0, 124, null);
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1895365955);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)380@13982L140,380@13967L155:ActionCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1895365955, i2, -1, "com.moneyfarm.ds.composables.Preview (ActionCard.kt:379)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(810780351, true, new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$42;
                    Preview$lambda$42 = ActionCardKt.Preview$lambda$42(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$42;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$43;
                    Preview$lambda$43 = ActionCardKt.Preview$lambda$43(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$43;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$42(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C381@14000L116,381@13992L124:ActionCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810780351, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (ActionCard.kt:381)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1497946365, true, new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$42$lambda$41;
                    Preview$lambda$42$lambda$41 = ActionCardKt.Preview$lambda$42$lambda$41(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$42$lambda$41;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$42$lambda$41(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C382@14014L92:ActionCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1497946365, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (ActionCard.kt:382)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1030741041, "C383@14083L9:ActionCard.kt#o4hur0");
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ActionCardFullPreview(ActionCardInteraction actionCardInteraction, List<Tag> list, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List<ActionCardListItem> list2, String str2, Composer composer, final int i, final int i2) {
        ActionCardInteraction actionCardInteraction2;
        int i3;
        List<Tag> list3;
        ActionCardImage actionCardImage2;
        ActionCardTitle actionCardTitle2;
        String str3;
        List<ActionCardListItem> list4;
        int i4;
        String str4;
        Composer composer2;
        final ActionCardInteraction actionCardInteraction3;
        final List<Tag> list5;
        final ActionCardImage actionCardImage3;
        final ActionCardTitle actionCardTitle3;
        final String str5;
        final List<ActionCardListItem> list6;
        final String str6;
        ScopeUpdateScope endRestartGroup;
        int i5;
        boolean z;
        DefaultConstructorMarker defaultConstructorMarker;
        String str7;
        ActionCardInteraction actionCardInteraction4;
        List<Tag> list7;
        String str8;
        List<ActionCardListItem> list8;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Composer startRestartGroup = composer.startRestartGroup(-196768832);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardFullPreview)N(interaction,tags,image,title,body,listItems,caption)407@15036L205:ActionCard.kt#o4hur0");
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
            actionCardInteraction2 = actionCardInteraction;
        } else if ((i & 6) == 0) {
            actionCardInteraction2 = actionCardInteraction;
            i3 = (startRestartGroup.changed(actionCardInteraction2) ? 4 : 2) | i;
        } else {
            actionCardInteraction2 = actionCardInteraction;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                list3 = list;
                if (startRestartGroup.changedInstance(list3)) {
                    i10 = 32;
                    i3 |= i10;
                }
            } else {
                list3 = list;
            }
            i10 = 16;
            i3 |= i10;
        } else {
            list3 = list;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                actionCardImage2 = actionCardImage;
                if (startRestartGroup.changed(actionCardImage2)) {
                    i9 = 256;
                    i3 |= i9;
                }
            } else {
                actionCardImage2 = actionCardImage;
            }
            i9 = 128;
            i3 |= i9;
        } else {
            actionCardImage2 = actionCardImage;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                actionCardTitle2 = actionCardTitle;
                if (startRestartGroup.changed(actionCardTitle2)) {
                    i8 = 2048;
                    i3 |= i8;
                }
            } else {
                actionCardTitle2 = actionCardTitle;
            }
            i8 = 1024;
            i3 |= i8;
        } else {
            actionCardTitle2 = actionCardTitle;
        }
        int i12 = i2 & 16;
        if (i12 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            str3 = str;
            i3 |= startRestartGroup.changed(str3) ? 16384 : 8192;
            if ((196608 & i) != 0) {
                if ((i2 & 32) == 0) {
                    list4 = list2;
                    if (startRestartGroup.changedInstance(list4)) {
                        i7 = 131072;
                        i3 |= i7;
                    }
                } else {
                    list4 = list2;
                }
                i7 = 65536;
                i3 |= i7;
            } else {
                list4 = list2;
            }
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else if ((1572864 & i) == 0) {
                str4 = str2;
                i3 |= startRestartGroup.changed(str4) ? 1048576 : 524288;
                if (startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    startRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(startRestartGroup, "403@14893L2");
                    if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                        if (i11 != 0) {
                            actionCardInteraction2 = null;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            list3 = CollectionsKt.listOf((Object[]) new Tag[]{new Tag(MfTag.Style.Positive, "Tag 1", HugeIcons.INSTANCE.getIcon(ProfileChunk.PLATFORM_ANDROID)), new Tag(MfTag.Style.Info, "Tag 2", null, 4, null), new Tag(MfTag.Style.Info, "Tag 3", null, 4, null)});
                        }
                        if ((i2 & 4) != 0) {
                            z = false;
                            defaultConstructorMarker = null;
                            i3 &= -897;
                            actionCardImage2 = new ActionCardImage.Left(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon(ProfileChunk.PLATFORM_ANDROID))), false, 2, null);
                            i5 = 2;
                        } else {
                            i5 = 2;
                            z = false;
                            defaultConstructorMarker = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            actionCardTitle2 = new ActionCardTitle.Medium("ActionCard title", z, i5, defaultConstructorMarker);
                        }
                        if (i12 != 0) {
                            str3 = "ActionCard body";
                        }
                        if ((i2 & 32) != 0) {
                            ActionCardListItem[] actionCardListItemArr = new ActionCardListItem[3];
                            actionCardListItemArr[0] = new ActionCardListItem("Item 1", new ActionCardListItem.Style.Number(1), null, 4, null);
                            ActionCardListItem.Style.Bullet bullet = ActionCardListItem.Style.Bullet.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -116261982, "CC(remember):ActionCard.kt#9igjgp");
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda25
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
                            actionCardListItemArr[1] = new ActionCardListItem("Item 2", bullet, (Function0) rememberedValue);
                            actionCardListItemArr[2] = new ActionCardListItem("Item 3", ActionCardListItem.Style.Check.INSTANCE, null, 4, null);
                            list4 = CollectionsKt.listOf((Object[]) actionCardListItemArr);
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            str7 = "ActionCard caption";
                            actionCardInteraction4 = actionCardInteraction2;
                            list7 = list3;
                            str8 = str3;
                            list8 = list4;
                            i6 = -196768832;
                            ActionCardImage actionCardImage4 = actionCardImage2;
                            ActionCardTitle actionCardTitle4 = actionCardTitle2;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(i6, i3, -1, "com.moneyfarm.ds.composables.ActionCardFullPreview (ActionCard.kt:407)");
                            }
                            int i13 = i3 << 3;
                            composer2 = startRestartGroup;
                            ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), actionCardInteraction4, actionCardImage4, actionCardTitle4, str8, list7, list8, str7, null, composer2, (i13 & b.p) | 6 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 12) & 458752) | (3670016 & i13) | (i13 & 29360128), 256);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            actionCardInteraction3 = actionCardInteraction4;
                            actionCardImage3 = actionCardImage4;
                            actionCardTitle3 = actionCardTitle4;
                            str5 = str8;
                            list5 = list7;
                            list6 = list8;
                            str6 = str7;
                        }
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                    }
                    actionCardInteraction4 = actionCardInteraction2;
                    str8 = str3;
                    list8 = list4;
                    str7 = str4;
                    i6 = -196768832;
                    list7 = list3;
                    ActionCardImage actionCardImage42 = actionCardImage2;
                    ActionCardTitle actionCardTitle42 = actionCardTitle2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    int i132 = i3 << 3;
                    composer2 = startRestartGroup;
                    ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), actionCardInteraction4, actionCardImage42, actionCardTitle42, str8, list7, list8, str7, null, composer2, (i132 & b.p) | 6 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 12) & 458752) | (3670016 & i132) | (i132 & 29360128), 256);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    actionCardInteraction3 = actionCardInteraction4;
                    actionCardImage3 = actionCardImage42;
                    actionCardTitle3 = actionCardTitle42;
                    str5 = str8;
                    list5 = list7;
                    list6 = list8;
                    str6 = str7;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    actionCardInteraction3 = actionCardInteraction2;
                    list5 = list3;
                    actionCardImage3 = actionCardImage2;
                    actionCardTitle3 = actionCardTitle2;
                    str5 = str3;
                    list6 = list4;
                    str6 = str4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ActionCardFullPreview$lambda$46;
                            ActionCardFullPreview$lambda$46 = ActionCardKt.ActionCardFullPreview$lambda$46(ActionCardInteraction.this, list5, actionCardImage3, actionCardTitle3, str5, list6, str6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ActionCardFullPreview$lambda$46;
                        }
                    });
                    return;
                }
                return;
            }
            str4 = str2;
            if (startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str3 = str;
        if ((196608 & i) != 0) {
        }
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        str4 = str2;
        if (startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void ActionCardImageNonePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1766379807);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardImageNonePreview)422@15393L81:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1766379807, i, -1, "com.moneyfarm.ds.composables.ActionCardImageNonePreview (ActionCard.kt:421)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11456getLambda$41201436$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardImageNonePreview$lambda$47;
                    ActionCardImageNonePreview$lambda$47 = ActionCardKt.ActionCardImageNonePreview$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardImageNonePreview$lambda$47;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2116339933);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftPreview)433@15630L47:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2116339933, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftPreview (ActionCard.kt:432)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11454getLambda$2139589088$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftPreview$lambda$48;
                    ActionCardDuoToneLeftPreview$lambda$48 = ActionCardKt.ActionCardDuoToneLeftPreview$lambda$48(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftPreview$lambda$48;
                }
            });
        }
    }

    public static final void ActionCardDuoToneRightPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1533998112);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneRightPreview)442@15834L136:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1533998112, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneRightPreview (ActionCard.kt:441)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11455getLambda$323811587$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneRightPreview$lambda$49;
                    ActionCardDuoToneRightPreview$lambda$49 = ActionCardKt.ActionCardDuoToneRightPreview$lambda$49(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneRightPreview$lambda$49;
                }
            });
        }
    }

    public static final void ActionCardDrawableLeftPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-766705497);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDrawableLeftPreview)453@16127L160:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-766705497, i, -1, "com.moneyfarm.ds.composables.ActionCardDrawableLeftPreview (ActionCard.kt:452)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.getLambda$443481028$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDrawableLeftPreview$lambda$50;
                    ActionCardDrawableLeftPreview$lambda$50 = ActionCardKt.ActionCardDrawableLeftPreview$lambda$50(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDrawableLeftPreview$lambda$50;
                }
            });
        }
    }

    public static final void ActionCardDrawableLeftNoClipPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(691028150);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDrawableLeftNoClipPreview)464@16450L181:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(691028150, i, -1, "com.moneyfarm.ds.composables.ActionCardDrawableLeftNoClipPreview (ActionCard.kt:463)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11458getLambda$826363373$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDrawableLeftNoClipPreview$lambda$51;
                    ActionCardDrawableLeftNoClipPreview$lambda$51 = ActionCardKt.ActionCardDrawableLeftNoClipPreview$lambda$51(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDrawableLeftNoClipPreview$lambda$51;
                }
            });
        }
    }

    public static final void ActionCardDrawableRightPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-714093226);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDrawableRightPreview)475@16789L161:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-714093226, i, -1, "com.moneyfarm.ds.composables.ActionCardDrawableRightPreview (ActionCard.kt:474)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11451getLambda$1853016615$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDrawableRightPreview$lambda$52;
                    ActionCardDrawableRightPreview$lambda$52 = ActionCardKt.ActionCardDrawableRightPreview$lambda$52(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDrawableRightPreview$lambda$52;
                }
            });
        }
    }

    public static final void ActionCardDrawableRightNoClipPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1802276389);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDrawableRightNoClipPreview)486@17114L182:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1802276389, i, -1, "com.moneyfarm.ds.composables.ActionCardDrawableRightNoClipPreview (ActionCard.kt:485)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.getLambda$2007779432$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDrawableRightNoClipPreview$lambda$53;
                    ActionCardDrawableRightNoClipPreview$lambda$53 = ActionCardKt.ActionCardDrawableRightNoClipPreview$lambda$53(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDrawableRightNoClipPreview$lambda$53;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithCheckboxFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1949632654);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithCheckboxFilledPreview)497@17470L204:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949632654, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithCheckboxFilledPreview (ActionCard.kt:496)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11449getLambda$1224410635$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithCheckboxFilledPreview$lambda$54;
                    ActionCardDuoToneLeftWithCheckboxFilledPreview$lambda$54 = ActionCardKt.ActionCardDuoToneLeftWithCheckboxFilledPreview$lambda$54(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithCheckboxFilledPreview$lambda$54;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithCheckboxPartialPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1277129355);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithCheckboxPartialPreview)509@17849L205:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1277129355, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithCheckboxPartialPreview (ActionCard.kt:508)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11452getLambda$2010791832$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithCheckboxPartialPreview$lambda$55;
                    ActionCardDuoToneLeftWithCheckboxPartialPreview$lambda$55 = ActionCardKt.ActionCardDuoToneLeftWithCheckboxPartialPreview$lambda$55(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithCheckboxPartialPreview$lambda$55;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithCheckboxEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1947622207);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithCheckboxEmptyPreview)521@18227L203:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1947622207, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithCheckboxEmptyPreview (ActionCard.kt:520)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.getLambda$169901148$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithCheckboxEmptyPreview$lambda$56;
                    ActionCardDuoToneLeftWithCheckboxEmptyPreview$lambda$56 = ActionCardKt.ActionCardDuoToneLeftWithCheckboxEmptyPreview$lambda$56(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithCheckboxEmptyPreview$lambda$56;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithRadioFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(992085484);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithRadioFilledPreview)533@18601L207:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(992085484, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithRadioFilledPreview (ActionCard.kt:532)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11453getLambda$2071213495$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithRadioFilledPreview$lambda$57;
                    ActionCardDuoToneLeftWithRadioFilledPreview$lambda$57 = ActionCardKt.ActionCardDuoToneLeftWithRadioFilledPreview$lambda$57(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithRadioFilledPreview$lambda$57;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithRadioEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1698261627);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithRadioEmptyPreview)545@18978L206:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1698261627, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithRadioEmptyPreview (ActionCard.kt:544)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.getLambda$1528058248$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithRadioEmptyPreview$lambda$58;
                    ActionCardDuoToneLeftWithRadioEmptyPreview$lambda$58 = ActionCardKt.ActionCardDuoToneLeftWithRadioEmptyPreview$lambda$58(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithRadioEmptyPreview$lambda$58;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithChevronPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1238808878);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithChevronPreview)557@19351L152:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1238808878, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithChevronPreview (ActionCard.kt:556)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11450getLambda$1243401205$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithChevronPreview$lambda$59;
                    ActionCardDuoToneLeftWithChevronPreview$lambda$59 = ActionCardKt.ActionCardDuoToneLeftWithChevronPreview$lambda$59(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithChevronPreview$lambda$59;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1828548926);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithIconPreview)569@19667L180:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1828548926, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithIconPreview (ActionCard.kt:568)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.getLambda$2034051969$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithIconPreview$lambda$60;
                    ActionCardDuoToneLeftWithIconPreview$lambda$60 = ActionCardKt.ActionCardDuoToneLeftWithIconPreview$lambda$60(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithIconPreview$lambda$60;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(509105273);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithCtaPreview)581@20010L161:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(509105273, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithCtaPreview (ActionCard.kt:580)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11448getLambda$1008286250$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithCtaPreview$lambda$61;
                    ActionCardDuoToneLeftWithCtaPreview$lambda$61 = ActionCardKt.ActionCardDuoToneLeftWithCtaPreview$lambda$61(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithCtaPreview$lambda$61;
                }
            });
        }
    }

    public static final void ActionCardDuoToneLeftWithLinkPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-784992803);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardDuoToneLeftWithLinkPreview)593@20335L163:ActionCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-784992803, i, -1, "com.moneyfarm.ds.composables.ActionCardDuoToneLeftWithLinkPreview (ActionCard.kt:592)");
            }
            Preview(ComposableSingletons$ActionCardKt.INSTANCE.m11457getLambda$579489760$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardDuoToneLeftWithLinkPreview$lambda$62;
                    ActionCardDuoToneLeftWithLinkPreview$lambda$62 = ActionCardKt.ActionCardDuoToneLeftWithLinkPreview$lambda$62(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardDuoToneLeftWithLinkPreview$lambda$62;
                }
            });
        }
    }
}
