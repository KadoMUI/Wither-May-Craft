"""Optional static textured front preview (requires numpy and Pillow).
Not a substitute for Epic Fight animated client verification.
"""
from pathlib import Path
import json,sys,numpy as np
from PIL import Image
r=Path(__file__).resolve().parents[1];v=json.loads((r/'src/main/resources/assets/wmc/animmodels/entity/vergil.json').read_text())['vertices'];p=np.array(v['positions']['array']).reshape(-1,3);uv=np.array(v['uvs']['array']).reshape(-1,2);n=np.array(v['normals']['array']).reshape(-1,3);tex=np.array(Image.open(r/'src/main/resources/assets/wmc/textures/entities/vergil.png').convert('RGBA'));# Include EF's 180-degree renderer yaw in this world-facing preview.
p[:,0]*=-1;p[:,1]*=-1;n[:,0]*=-1;n[:,1]*=-1
width,height=350,760;scale=height*.91/(p[:,2].max()-p[:,2].min());proj=np.column_stack((width/2+p[:,0]*scale,25+(p[:,2].max()-p[:,2])*scale));depth=np.full((height,width),np.inf);out=np.zeros((height,width,4),dtype=np.uint8)
for part in v['parts'].values():
 a=part['array']
 for i in range(0,len(a),9):
  ids=a[i:i+9:3]
  if n[ids[0],1]>=0:continue
  q=proj[ids];xs=q[:,0];ys=q[:,1];xmin=max(0,int(xs.min()));xmax=min(width-1,int(xs.max())+1);ymin=max(0,int(ys.min()));ymax=min(height-1,int(ys.max())+1)
  den=(ys[1]-ys[2])*(xs[0]-xs[2])+(xs[2]-xs[1])*(ys[0]-ys[2])
  if abs(den)<1e-8:continue
  yy,xx=np.mgrid[ymin:ymax+1,xmin:xmax+1];xx=xx+.5;yy=yy+.5
  w0=((ys[1]-ys[2])*(xx-xs[2])+(xs[2]-xs[1])*(yy-ys[2]))/den;w1=((ys[2]-ys[0])*(xx-xs[2])+(xs[0]-xs[2])*(yy-ys[2]))/den;w2=1-w0-w1
  z=w0*p[ids[0],1]+w1*p[ids[1],1]+w2*p[ids[2],1];u=uv[ids[0],0]+w1*(uv[ids[1],0]-uv[ids[0],0])+w2*(uv[ids[2],0]-uv[ids[0],0]);t=uv[ids[0],1]+w1*(uv[ids[1],1]-uv[ids[0],1])+w2*(uv[ids[2],1]-uv[ids[0],1]);color=tex[np.clip((t*tex.shape[0]).astype(int),0,tex.shape[0]-1),np.clip((u*tex.shape[1]).astype(int),0,tex.shape[1]-1)]
  region=depth[ymin:ymax+1,xmin:xmax+1];mask=(w0>=-1e-8)&(w1>=-1e-8)&(w2>=-1e-8)&(z<region)&(color[:,:,3]>0);region[mask]=z[mask];out[ymin:ymax+1,xmin:xmax+1][mask]=color[mask]
Image.fromarray(out).save(sys.argv[1] if len(sys.argv)>1 else 'vergil-textured-front.png')
