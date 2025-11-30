package com.moneyfarm.ds.accompanist.placeholder;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: Placeholder.kt */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2*\b\u0002\u0010\n\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102*\b\u0002\u0010\u0011\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001aU\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a.\u0010\u001f\u001a\u00020 *\u00020\u00162\u0006\u0010!\u001a\u00020\"2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020 0\u000b¢\u0006\u0002\b\u0010H\u0082\b¨\u0006$²\u0006\n\u0010%\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"placeholder", "Landroidx/compose/ui/Modifier;", "visible", "", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "shape", "Landroidx/compose/ui/graphics/Shape;", "highlight", "Lcom/moneyfarm/ds/accompanist/placeholder/PlaceholderHighlight;", "placeholderFadeTransitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "contentFadeTransitionSpec", "placeholder-cf5BqRc", "(Landroidx/compose/ui/Modifier;ZJLandroidx/compose/ui/graphics/Shape;Lcom/moneyfarm/ds/accompanist/placeholder/PlaceholderHighlight;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "drawPlaceholder", "Landroidx/compose/ui/graphics/Outline;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "progress", "lastOutline", "lastLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "lastSize", "Landroidx/compose/ui/geometry/Size;", "drawPlaceholder-hpmOzss", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Shape;JLcom/moneyfarm/ds/accompanist/placeholder/PlaceholderHighlight;FLandroidx/compose/ui/graphics/Outline;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/geometry/Size;)Landroidx/compose/ui/graphics/Outline;", "withLayer", "", "paint", "Landroidx/compose/ui/graphics/Paint;", "drawBlock", "designSystem_playStoreRelease", "highlightProgress", "placeholderAlpha", "contentAlpha"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PlaceholderKt {
    /* renamed from: placeholder-cf5BqRc$default, reason: not valid java name */
    public static /* synthetic */ Modifier m11285placeholdercf5BqRc$default(Modifier modifier, boolean z, long j, Shape shape, PlaceholderHighlight placeholderHighlight, Function3 function3, Function3 function32, int i, Object obj) {
        if ((i & 4) != 0) {
            shape = RectangleShapeKt.getRectangleShape();
        }
        Shape shape2 = shape;
        if ((i & 8) != 0) {
            placeholderHighlight = null;
        }
        PlaceholderHighlight placeholderHighlight2 = placeholderHighlight;
        if ((i & 16) != 0) {
            function3 = new Function3() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    SpringSpec placeholder_cf5BqRc$lambda$0;
                    placeholder_cf5BqRc$lambda$0 = PlaceholderKt.placeholder_cf5BqRc$lambda$0((Transition.Segment) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return placeholder_cf5BqRc$lambda$0;
                }
            };
        }
        return m11284placeholdercf5BqRc(modifier, z, j, shape2, placeholderHighlight2, function3, (i & 32) != 0 ? new Function3() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                SpringSpec placeholder_cf5BqRc$lambda$1;
                placeholder_cf5BqRc$lambda$1 = PlaceholderKt.placeholder_cf5BqRc$lambda$1((Transition.Segment) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return placeholder_cf5BqRc$lambda$1;
            }
        } : function32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpringSpec placeholder_cf5BqRc$lambda$0(Transition.Segment segment, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        composer.startReplaceGroup(-1993189408);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1993189408, i, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous> (Placeholder.kt:109)");
        }
        SpringSpec spring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return spring$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpringSpec placeholder_cf5BqRc$lambda$1(Transition.Segment segment, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        composer.startReplaceGroup(-445620122);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-445620122, i, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous> (Placeholder.kt:110)");
        }
        SpringSpec spring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return spring$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier placeholder_cf5BqRc$lambda$21(Function3 function3, Function3 function32, final PlaceholderHighlight placeholderHighlight, boolean z, final long j, final Shape shape, Modifier composed, Composer composer, int i) {
        Ref ref;
        Ref ref2;
        Object currentState;
        boolean z2;
        Ref ref3;
        Object currentState2;
        Snapshot.Companion companion;
        Snapshot currentThreadSnapshot;
        Function1<Object, Unit> readObserver;
        Snapshot makeCurrentNonObservable;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1969878588);
        ComposerKt.sourceInformation(composer, "C122@5470L24,123@5525L35,124@5583L27,127@5696L36,130@5800L44,133@5910L60,135@6011L201,140@6248L193,157@6925L20,158@6950L2083:Placeholder.kt#dxea5l");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1969878588, i, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous> (Placeholder.kt:122)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1027252492, "CC(remember):Placeholder.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Ref();
            composer.updateRememberedValue(rememberedValue);
        }
        Ref ref4 = (Ref) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1027250721, "CC(remember):Placeholder.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Ref();
            composer.updateRememberedValue(rememberedValue2);
        }
        Ref ref5 = (Ref) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1027248873, "CC(remember):Placeholder.kt#9igjgp");
        Object rememberedValue3 = composer.rememberedValue();
        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Ref();
            composer.updateRememberedValue(rememberedValue3);
        }
        Ref ref6 = (Ref) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1027245248, "CC(remember):Placeholder.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
            composer.updateRememberedValue(rememberedValue4);
        }
        final MutableFloatState mutableFloatState = (MutableFloatState) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1027241912, "CC(remember):Placeholder.kt#9igjgp");
        Object rememberedValue5 = composer.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new MutableTransitionState(Boolean.valueOf(z));
            composer.updateRememberedValue(rememberedValue5);
        }
        MutableTransitionState mutableTransitionState = (MutableTransitionState) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer);
        mutableTransitionState.setTargetState$animation_core(Boolean.valueOf(z));
        final Transition rememberTransition = TransitionKt.rememberTransition(mutableTransitionState, "placeholder_crossfade", composer, MutableTransitionState.$stable | 48, 0);
        ComposerKt.sourceInformationMarkerStart(composer, 844118987, "CC(animateFloat)N(transitionSpec,label,targetValueByState)1951@83597L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(composer, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (rememberTransition.isSeeking()) {
            ref = ref6;
            ref2 = ref5;
            composer.startReplaceGroup(1666853325);
            composer.endReplaceGroup();
            currentState = rememberTransition.getCurrentState();
        } else {
            composer.startReplaceGroup(1666599280);
            ComposerKt.sourceInformation(composer, "1844@78495L67");
            ComposerKt.sourceInformationMarkerStart(composer, -1054611820, "CC(remember):Transition.kt#9igjgp");
            boolean changed = composer.changed(rememberTransition);
            currentState = composer.rememberedValue();
            if (changed || currentState == Composer.INSTANCE.getEmpty()) {
                companion = Snapshot.INSTANCE;
                currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                ref = ref6;
                makeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                ref2 = ref5;
                try {
                    Object currentState3 = rememberTransition.getCurrentState();
                    companion.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    composer.updateRememberedValue(currentState3);
                    currentState = currentState3;
                } finally {
                }
            } else {
                ref = ref6;
                ref2 = ref5;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        }
        boolean booleanValue = ((Boolean) currentState).booleanValue();
        composer.startReplaceGroup(145432161);
        ComposerKt.sourceInformation(composer, "CN(placeholderVisible):Placeholder.kt#dxea5l");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(145432161, 0, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous>.<anonymous> (Placeholder.kt:138)");
        }
        float f = booleanValue ? 1.0f : 0.0f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float valueOf = Float.valueOf(f);
        ComposerKt.sourceInformationMarkerStart(composer, -1054592126, "CC(remember):Transition.kt#9igjgp");
        boolean changed2 = composer.changed(rememberTransition);
        Object rememberedValue6 = composer.rememberedValue();
        if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$placeholder_cf5BqRc$lambda$21$$inlined$animateFloat$1
                /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Transition.this.getTargetState();
                }
            });
            composer.updateRememberedValue(rememberedValue6);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        boolean booleanValue2 = ((Boolean) ((State) rememberedValue6).getValue()).booleanValue();
        composer.startReplaceGroup(145432161);
        ComposerKt.sourceInformation(composer, "CN(placeholderVisible):Placeholder.kt#dxea5l");
        if (ComposerKt.isTraceInProgress()) {
            z2 = booleanValue2;
            ref3 = ref4;
            ComposerKt.traceEventStart(145432161, 0, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous>.<anonymous> (Placeholder.kt:138)");
        } else {
            z2 = booleanValue2;
            ref3 = ref4;
        }
        float f2 = z2 ? 1.0f : 0.0f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float valueOf2 = Float.valueOf(f2);
        ComposerKt.sourceInformationMarkerStart(composer, -1054589058, "CC(remember):Transition.kt#9igjgp");
        boolean changed3 = composer.changed(rememberTransition);
        Object rememberedValue7 = composer.rememberedValue();
        if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$placeholder_cf5BqRc$lambda$21$$inlined$animateFloat$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Transition.Segment<Boolean> invoke() {
                    return Transition.this.getSegment();
                }
            });
            composer.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State createTransitionAnimation = TransitionKt.createTransitionAnimation(rememberTransition, valueOf, valueOf2, (FiniteAnimationSpec) function3.invoke(((State) rememberedValue7).getValue(), composer, 0), vectorConverter, "placeholder_fade", composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 844118987, "CC(animateFloat)N(transitionSpec,label,targetValueByState)1951@83597L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> vectorConverter2 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(composer, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (rememberTransition.isSeeking()) {
            composer.startReplaceGroup(1666853325);
            composer.endReplaceGroup();
            currentState2 = rememberTransition.getCurrentState();
        } else {
            composer.startReplaceGroup(1666599280);
            ComposerKt.sourceInformation(composer, "1844@78495L67");
            ComposerKt.sourceInformationMarkerStart(composer, -1054611820, "CC(remember):Transition.kt#9igjgp");
            boolean changed4 = composer.changed(rememberTransition);
            currentState2 = composer.rememberedValue();
            if (changed4 || currentState2 == Composer.INSTANCE.getEmpty()) {
                companion = Snapshot.INSTANCE;
                currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                makeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    Object currentState4 = rememberTransition.getCurrentState();
                    companion.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    composer.updateRememberedValue(currentState4);
                    currentState2 = currentState4;
                } finally {
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        }
        boolean booleanValue3 = ((Boolean) currentState2).booleanValue();
        composer.startReplaceGroup(-542739429);
        ComposerKt.sourceInformation(composer, "CN(placeholderVisible):Placeholder.kt#dxea5l");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-542739429, 0, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous>.<anonymous> (Placeholder.kt:143)");
        }
        float f3 = booleanValue3 ? 0.0f : 1.0f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float valueOf3 = Float.valueOf(f3);
        ComposerKt.sourceInformationMarkerStart(composer, -1054592126, "CC(remember):Transition.kt#9igjgp");
        boolean changed5 = composer.changed(rememberTransition);
        Object rememberedValue8 = composer.rememberedValue();
        if (changed5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$placeholder_cf5BqRc$lambda$21$$inlined$animateFloat$3
                /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Transition.this.getTargetState();
                }
            });
            composer.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        boolean booleanValue4 = ((Boolean) ((State) rememberedValue8).getValue()).booleanValue();
        composer.startReplaceGroup(-542739429);
        ComposerKt.sourceInformation(composer, "CN(placeholderVisible):Placeholder.kt#dxea5l");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-542739429, 0, -1, "com.moneyfarm.ds.accompanist.placeholder.placeholder.<anonymous>.<anonymous> (Placeholder.kt:143)");
        }
        float f4 = booleanValue4 ? 0.0f : 1.0f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float valueOf4 = Float.valueOf(f4);
        ComposerKt.sourceInformationMarkerStart(composer, -1054589058, "CC(remember):Transition.kt#9igjgp");
        boolean changed6 = composer.changed(rememberTransition);
        Object rememberedValue9 = composer.rememberedValue();
        if (changed6 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$placeholder_cf5BqRc$lambda$21$$inlined$animateFloat$4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Transition.Segment<Boolean> invoke() {
                    return Transition.this.getSegment();
                }
            });
            composer.updateRememberedValue(rememberedValue9);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State createTransitionAnimation2 = TransitionKt.createTransitionAnimation(rememberTransition, valueOf3, valueOf4, (FiniteAnimationSpec) function32.invoke(((State) rememberedValue9).getValue(), composer, 0), vectorConverter2, "content_fade", composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
        Composer composer2 = composer;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        InfiniteRepeatableSpec<Float> animationSpec = placeholderHighlight != null ? placeholderHighlight.getAnimationSpec() : null;
        if (animationSpec == null || (!z && placeholder_cf5BqRc$lambda$21$lambda$12(createTransitionAnimation) < 0.01f)) {
            composer2.startReplaceGroup(-1785484154);
        } else {
            composer2.startReplaceGroup(-1778870707);
            ComposerKt.sourceInformation(composer2, "149@6693L28,150@6769L126");
            State<Float> animateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition(null, composer2, 0, 1), 0.0f, 1.0f, animationSpec, null, composer2, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9), 8);
            composer2 = composer2;
            mutableFloatState.setFloatValue(animateFloat.getValue().floatValue());
        }
        composer2.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(composer2, -1027205936, "CC(remember):Placeholder.kt#9igjgp");
        Object rememberedValue10 = composer2.rememberedValue();
        if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
            rememberedValue10 = AndroidPaint_androidKt.Paint();
            composer2.updateRememberedValue(rememberedValue10);
        }
        final Paint paint = (Paint) rememberedValue10;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerStart(composer2, -1027203073, "CC(remember):Placeholder.kt#9igjgp");
        boolean changed7 = composer2.changed(j) | composer2.changed(shape) | composer2.changed(placeholderHighlight);
        Object rememberedValue11 = composer2.rememberedValue();
        if (changed7 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
            final Ref ref7 = ref;
            final Ref ref8 = ref2;
            final Ref ref9 = ref3;
            rememberedValue11 = DrawModifierKt.drawWithContent(composed, new Function1() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit placeholder_cf5BqRc$lambda$21$lambda$20$lambda$19;
                    placeholder_cf5BqRc$lambda$21$lambda$20$lambda$19 = PlaceholderKt.placeholder_cf5BqRc$lambda$21$lambda$20$lambda$19(Paint.this, ref7, shape, j, placeholderHighlight, ref8, ref9, createTransitionAnimation2, createTransitionAnimation, mutableFloatState, (ContentDrawScope) obj);
                    return placeholder_cf5BqRc$lambda$21$lambda$20$lambda$19;
                }
            });
            composer2.updateRememberedValue(rememberedValue11);
        }
        Modifier modifier = (Modifier) rememberedValue11;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer2.endReplaceGroup();
        return modifier;
    }

    private static final float placeholder_cf5BqRc$lambda$21$lambda$7(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit placeholder_cf5BqRc$lambda$21$lambda$20$lambda$19(Paint paint, Ref ref, Shape shape, long j, PlaceholderHighlight placeholderHighlight, Ref ref2, Ref ref3, State state, State state2, MutableFloatState mutableFloatState, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        float placeholder_cf5BqRc$lambda$21$lambda$14 = placeholder_cf5BqRc$lambda$21$lambda$14(state);
        if (0.01f <= placeholder_cf5BqRc$lambda$21$lambda$14 && placeholder_cf5BqRc$lambda$21$lambda$14 <= 0.99f) {
            paint.setAlpha(placeholder_cf5BqRc$lambda$21$lambda$14(state));
            ContentDrawScope contentDrawScope = drawWithContent;
            Canvas canvas = contentDrawScope.getDrawContext().getCanvas();
            canvas.saveLayer(SizeKt.m5924toRectuvyYCjk(contentDrawScope.mo6683getSizeNHjbRc()), paint);
            drawWithContent.drawContent();
            canvas.restore();
        } else if (placeholder_cf5BqRc$lambda$21$lambda$14(state) >= 0.99f) {
            drawWithContent.drawContent();
        }
        float placeholder_cf5BqRc$lambda$21$lambda$12 = placeholder_cf5BqRc$lambda$21$lambda$12(state2);
        if (0.01f <= placeholder_cf5BqRc$lambda$21$lambda$12 && placeholder_cf5BqRc$lambda$21$lambda$12 <= 0.99f) {
            paint.setAlpha(placeholder_cf5BqRc$lambda$21$lambda$12(state2));
            ContentDrawScope contentDrawScope2 = drawWithContent;
            Canvas canvas2 = contentDrawScope2.getDrawContext().getCanvas();
            canvas2.saveLayer(SizeKt.m5924toRectuvyYCjk(contentDrawScope2.mo6683getSizeNHjbRc()), paint);
            ref.setValue(m11283drawPlaceholderhpmOzss(contentDrawScope2, shape, j, placeholderHighlight, placeholder_cf5BqRc$lambda$21$lambda$7(mutableFloatState), (Outline) ref.getValue(), (LayoutDirection) ref2.getValue(), (Size) ref3.getValue()));
            canvas2.restore();
        } else if (placeholder_cf5BqRc$lambda$21$lambda$12(state2) >= 0.99f) {
            ref.setValue(m11283drawPlaceholderhpmOzss(drawWithContent, shape, j, placeholderHighlight, placeholder_cf5BqRc$lambda$21$lambda$7(mutableFloatState), (Outline) ref.getValue(), (LayoutDirection) ref2.getValue(), (Size) ref3.getValue()));
        }
        ref3.setValue(Size.m5891boximpl(drawWithContent.mo6683getSizeNHjbRc()));
        ref2.setValue(drawWithContent.getLayoutDirection());
        return Unit.INSTANCE;
    }

    /* renamed from: drawPlaceholder-hpmOzss, reason: not valid java name */
    private static final Outline m11283drawPlaceholderhpmOzss(DrawScope drawScope, Shape shape, long j, PlaceholderHighlight placeholderHighlight, float f, Outline outline, LayoutDirection layoutDirection, Size size) {
        Outline outline2 = null;
        if (shape == RectangleShapeKt.getRectangleShape()) {
            DrawScope.m6677drawRectnJ9OG0$default(drawScope, j, 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            if (placeholderHighlight != null) {
                DrawScope.m6676drawRectAsUm42w$default(drawScope, placeholderHighlight.mo11274brushd16Qtg0(f, drawScope.mo6683getSizeNHjbRc()), 0L, 0L, placeholderHighlight.alpha(f), null, null, 0, 118, null);
            }
            return null;
        }
        if (Size.m5898equalsimpl(drawScope.mo6683getSizeNHjbRc(), size) && drawScope.getLayoutDirection() == layoutDirection) {
            outline2 = outline;
        }
        if (outline2 == null) {
            outline2 = shape.mo710createOutlinePq9zytI(drawScope.mo6683getSizeNHjbRc(), drawScope.getLayoutDirection(), drawScope);
        }
        Outline outline3 = outline2;
        OutlineKt.m6375drawOutlinewDX37Ww$default(drawScope, outline3, j, 0.0f, null, null, 0, 60, null);
        if (placeholderHighlight != null) {
            OutlineKt.m6373drawOutlinehn5TExg$default(drawScope, outline3, placeholderHighlight.mo11274brushd16Qtg0(f, drawScope.mo6683getSizeNHjbRc()), placeholderHighlight.alpha(f), null, null, 0, 56, null);
        }
        return outline3;
    }

    /* renamed from: placeholder-cf5BqRc, reason: not valid java name */
    public static final Modifier m11284placeholdercf5BqRc(Modifier placeholder, final boolean z, final long j, final Shape shape, final PlaceholderHighlight placeholderHighlight, final Function3<? super Transition.Segment<Boolean>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> placeholderFadeTransitionSpec, final Function3<? super Transition.Segment<Boolean>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> contentFadeTransitionSpec) {
        Intrinsics.checkNotNullParameter(placeholder, "$this$placeholder");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(placeholderFadeTransitionSpec, "placeholderFadeTransitionSpec");
        Intrinsics.checkNotNullParameter(contentFadeTransitionSpec, "contentFadeTransitionSpec");
        return ComposedModifierKt.composed(placeholder, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<InspectorInfo, Unit>() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$placeholder-cf5BqRc$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                invoke2(inspectorInfo);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InspectorInfo inspectorInfo) {
                inspectorInfo.setName("placeholder");
                inspectorInfo.setValue(Boolean.valueOf(z));
                inspectorInfo.getProperties().set("visible", Boolean.valueOf(z));
                inspectorInfo.getProperties().set(TypedValues.Custom.S_COLOR, Color.m6094boximpl(j));
                inspectorInfo.getProperties().set("highlight", placeholderHighlight);
                inspectorInfo.getProperties().set("shape", shape);
            }
        } : InspectableValueKt.getNoInspectorInfo(), new Function3() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier placeholder_cf5BqRc$lambda$21;
                placeholder_cf5BqRc$lambda$21 = PlaceholderKt.placeholder_cf5BqRc$lambda$21(Function3.this, contentFadeTransitionSpec, placeholderHighlight, z, j, shape, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return placeholder_cf5BqRc$lambda$21;
            }
        });
    }

    private static final void withLayer(DrawScope drawScope, Paint paint, Function1<? super DrawScope, Unit> function1) {
        Canvas canvas = drawScope.getDrawContext().getCanvas();
        canvas.saveLayer(SizeKt.m5924toRectuvyYCjk(drawScope.mo6683getSizeNHjbRc()), paint);
        function1.invoke(drawScope);
        canvas.restore();
    }

    private static final float placeholder_cf5BqRc$lambda$21$lambda$12(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float placeholder_cf5BqRc$lambda$21$lambda$14(State<Float> state) {
        return state.getValue().floatValue();
    }
}
