package com.moneyfarm.sections.developeroptions.fragments;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.TimeFrame;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import okhttp3.ResponseBody;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: DevOptsFirebaseStorageChartFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment$onViewCreated$1", f = "DevOptsFirebaseStorageChartFragment.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class DevOptsFirebaseStorageChartFragment$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DevOptsFirebaseStorageChartFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevOptsFirebaseStorageChartFragment$onViewCreated$1(DevOptsFirebaseStorageChartFragment devOptsFirebaseStorageChartFragment, String str, Continuation<? super DevOptsFirebaseStorageChartFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = devOptsFirebaseStorageChartFragment;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DevOptsFirebaseStorageChartFragment$onViewCreated$1(this.this$0, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DevOptsFirebaseStorageChartFragment$onViewCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (r0 == null) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m22924constructorimpl;
        Map map;
        PerformanceLinearChartView mChartView;
        PerformanceLinearChartView mChartView2;
        double parseDouble;
        double parseDouble2;
        double parseDouble3;
        double parseDouble4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = Datamanager.genericGET$default(this.this$0.getDatamanager(), (Activity) null, (Map) null, this.$url, this, 2, (Object) null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ResponseBody responseBody = (ResponseBody) obj;
        new TypeToken<Map<String, ? extends Object>>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment$onViewCreated$1$type$1
        }.getType();
        if (responseBody != null) {
            try {
                String string = responseBody.string();
                if (string != null) {
                    SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                    Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment$onViewCreated$1$invokeSuspend$lambda$0$$inlined$deserializeWithFallback$1
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Json kotlinxJson = serializationUtils.getKotlinxJson();
                        m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), string));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                    if (m22927exceptionOrNullimpl != null) {
                        Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(string, type);
                        SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                        SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                        String simpleName = Reflection.getOrCreateKotlinClass(Map.class).getSimpleName();
                        if (simpleName == null) {
                            simpleName = "Unknown";
                        }
                        SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                        m22924constructorimpl = fromJson;
                    }
                    map = (Map) m22924constructorimpl;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        map = MapsKt.emptyMap();
        Object obj2 = map.get("items");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
        List<Map> list = (List) obj2;
        DevOptsFirebaseStorageChartFragment devOptsFirebaseStorageChartFragment = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Map map2 : list) {
            Object obj3 = map2.get(StringLookupFactory.KEY_DATE);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            parseDouble = devOptsFirebaseStorageChartFragment.parseDouble(map2.get("linearValue"));
            Double boxDouble = Boxing.boxDouble(parseDouble);
            parseDouble2 = devOptsFirebaseStorageChartFragment.parseDouble(map2.get("steppedValue"));
            Double boxDouble2 = Boxing.boxDouble(parseDouble2);
            parseDouble3 = devOptsFirebaseStorageChartFragment.parseDouble(map2.get("performanceValue"));
            Double boxDouble3 = Boxing.boxDouble(parseDouble3);
            parseDouble4 = devOptsFirebaseStorageChartFragment.parseDouble(map2.get("performanceValue"));
            arrayList.add(new HistorySeries((String) obj3, boxDouble, boxDouble2, boxDouble3, Boxing.boxDouble(parseDouble4)));
        }
        final ArrayList arrayList2 = arrayList;
        mChartView = this.this$0.getMChartView();
        Set<? extends TimeFrame> of = SetsKt.setOf((Object[]) new TimeFrame.Preset[]{TimeFrame.Preset.ONE_MONTH, TimeFrame.Preset.THREE_MONTHS, TimeFrame.Preset.SIX_MONTHS, TimeFrame.Preset.ONE_YEAR, TimeFrame.Preset.ALL});
        final DevOptsFirebaseStorageChartFragment devOptsFirebaseStorageChartFragment2 = this.this$0;
        mChartView.setupTimeFrames(of, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment$onViewCreated$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                Unit invokeSuspend$lambda$2;
                invokeSuspend$lambda$2 = DevOptsFirebaseStorageChartFragment$onViewCreated$1.invokeSuspend$lambda$2(DevOptsFirebaseStorageChartFragment.this, arrayList2, (TimeFrame) obj4);
                return invokeSuspend$lambda$2;
            }
        }, TimeFrame.Preset.ALL);
        mChartView2 = this.this$0.getMChartView();
        PerformanceLinearChartView.setParams$default(mChartView2, arrayList2, TimeFrame.Preset.ALL, PerformanceType.TimeWeighted, false, false, false, 56, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(DevOptsFirebaseStorageChartFragment devOptsFirebaseStorageChartFragment, List list, TimeFrame timeFrame) {
        PerformanceLinearChartView mChartView;
        mChartView = devOptsFirebaseStorageChartFragment.getMChartView();
        PerformanceLinearChartView.setParams$default(mChartView, list, timeFrame, PerformanceType.TimeWeighted, false, false, false, 56, null);
        return Unit.INSTANCE;
    }
}
