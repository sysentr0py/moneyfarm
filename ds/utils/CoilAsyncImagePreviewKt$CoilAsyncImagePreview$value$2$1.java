package com.moneyfarm.ds.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.ImageLoader;
import coil3.compose.AsyncImagePainter;
import coil3.compose.AsyncImagePreviewHandler;
import coil3.request.ImageRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CoilAsyncImagePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1 implements AsyncImagePreviewHandler {
    public static final CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1 INSTANCE = new CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1();

    CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // coil3.compose.AsyncImagePreviewHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handle(ImageLoader imageLoader, ImageRequest imageRequest, Continuation<? super AsyncImagePainter.State> continuation) {
        CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1 coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1;
        int i;
        if (continuation instanceof CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1) {
            coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1 = (CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1) continuation;
            if ((coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.label & Integer.MIN_VALUE) != 0) {
                coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.label -= Integer.MIN_VALUE;
                Object obj = coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.L$0 = SpillingKt.nullOutSpilledVariable(imageLoader);
                    coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.L$1 = SpillingKt.nullOutSpilledVariable(imageRequest);
                    coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.label = 1;
                    if (imageLoader.execute(imageRequest, coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new AsyncImagePainter.State.Loading(null);
            }
        }
        coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1 = new CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1(this, continuation);
        Object obj2 = coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1.label;
        if (i != 0) {
        }
        return new AsyncImagePainter.State.Loading(null);
    }
}
