import base64,pathlib
from PIL import Image,ImageDraw
root=pathlib.Path(__file__).resolve().parent.parent
icon=Image.open(__import__('io').BytesIO(base64.b64decode((root/'assets/nearsx-icon.png.b64').read_text()))).convert('RGB')
res=root/'app/src/main/res'
for d in ('ldpi','mdpi','hdpi','xhdpi','xxhdpi','xxxhdpi'):
    (res/f'mipmap-{d}').mkdir(parents=True,exist_ok=True)
sizes={'ldpi':36,'mdpi':48,'hdpi':72,'xhdpi':96,'xxhdpi':144,'xxxhdpi':192}
fg={'mdpi':108,'hdpi':162,'xhdpi':216,'xxhdpi':324,'xxxhdpi':432}
for d,s in sizes.items():
    im=icon.resize((s,s),Image.LANCZOS); im.save(res/f'mipmap-{d}/rustify.png')
    rnd=Image.new('RGBA',(s,s),(0,0,0,0)); mask=Image.new('L',(s,s),0)
    ImageDraw.Draw(mask).ellipse((0,0,s,s),fill=255); rnd.paste(im,(0,0)); rnd.putalpha(mask)
    rnd.save(res/f'mipmap-{d}/rustify_round.png')
    if d!='ldpi':
        im.save(res/f'mipmap-{d}/ic_launcher.webp'); rnd.save(res/f'mipmap-{d}/ic_launcher_round.webp')
for d,s in fg.items():
    inner=int(s*0.92); art=icon.resize((inner,inner),Image.LANCZOS)
    fgim=Image.new('RGBA',(s,s),(0,0,0,0)); fgim.paste(art,((s-inner)//2,(s-inner)//2))
    fgim.save(res/f'mipmap-{d}/rustify_foreground.png')
    mono=fgim.convert('L').point(lambda p:255 if p>70 else 0)
    m=Image.new('RGBA',(s,s),(255,255,255,0)); m.putalpha(mono); m.save(res/f'mipmap-{d}/rustify_monochrome.png')
icon.resize((512,512),Image.LANCZOS).save(res/'ic_launcher-web.png')
icon.resize((512,512),Image.LANCZOS).save(res/'playstore-icon.png')
print('NearsX icons generated')
